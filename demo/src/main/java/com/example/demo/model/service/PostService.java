
package com.example.demo.model.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.example.demo.model.domain.Member;
import com.example.demo.model.domain.Post;
import com.example.demo.model.dto.PostForm;
import com.example.demo.model.repository.MemberRepository;
import com.example.demo.model.repository.PostRepository;
import com.example.demo.model.repository.EnrollmentRepository;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired // [11주차] 단계 2 : 업로드 파일 저장소 (제공 코드)
    private FileStore fileStore;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    // 최신 글부터 목록에 보여준다.
    public List<Post> findAll() {
        return postRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
    }

    // 로그인한 회원을 작성자로 지정해 게시글을 저장한다.
    public Post write(PostForm form, String username) {
        validate(form);

        Member author = memberRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("회원이 존재하지 않습니다."));

        Post post = new Post();
        post.setTitle(form.getTitle().trim());
        post.setContent(form.getContent());
        post.setAuthor(author);
        post.setCreatedAt(LocalDateTime.now());
        post.setCapacity(form.getCapacity()); // [11주차] 단계 1 : 정원 (비우면 null = 일반 글)
        post.setPosterFile(fileStore.save(form.getPoster())); // [11주차] 단계 2 : 포스터 저장 → 파일 이름 (없으면 null)

        return postRepository.save(post);
    }

    // [11주차] 단계 3 : 바구니에 담긴 글들 (번호 목록으로 한 번에)
    public List<Post> findAllById(Collection<Long> ids) {
        return postRepository.findAllById(ids); // SELECT ... WHERE id IN (?, ?, ?)
    }

    public Post findById(Long id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "글이 존재하지 않습니다."));
    }

    public Post read(Long id) {
        Post post = findById(id);
        post.setViewCount(post.getViewCount() + 1);
        return postRepository.save(post);
    }

    // 수정 화면에 보여줄 글 조회
    public Post findForEdit(Long id) {
        Post post = findById(id);
        checkWriter(post);
        return post;
    }

    // 제목과 내용을 수정하고 수정 시간 기록
    public Post edit(Long id, PostForm form) {
        Post post = findForEdit(id);
        validate(form);

        post.setTitle(form.getTitle().trim());
        post.setContent(form.getContent());
        post.setUpdatedAt(LocalDateTime.now());

        return postRepository.save(post);
    }

    public void delete(Long id) {
        Post post = findById(id);
        if (!isAdmin()) {
            checkWriter(post);
        }

        // [11주차 연습문제 2] 신청자가 있는 모집글 삭제 방지
        if (enrollmentRepository.existsByPost(post)) {
            throw new IllegalStateException("신청자가 있는 모집글은 삭제할 수 없습니다.");
        }

        postRepository.delete(post);

        // [11주차 연습문제 2] 게시글 삭제 시 포스터 파일도 삭제
        if (post.getPosterFile() != null) {
            fileStore.delete(post.getPosterFile());
        }
    }

    private void checkWriter(Post post) {
        String loginUsername = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        if (!post.getAuthor().getUsername().equals(loginUsername)) {
            throw new AccessDeniedException("본인이 쓴 글만 수정·삭제할 수 있습니다.");
        }
    }

    private boolean isAdmin() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }

    private void validate(PostForm form) {
        // [11주차] 단계 1 : 모집 인원은 1~100명
        if (form.getCapacity() != null && (form.getCapacity() < 1 || form.getCapacity() > 100)) {
            throw new IllegalArgumentException("모집 인원은 1~100명으로 입력하세요.");
        }

        if (form.getTitle() == null || form.getTitle().isBlank()
                || form.getContent() == null || form.getContent().isBlank()) {
            throw new IllegalArgumentException("제목과 내용을 모두 입력하세요.");
        }

        if (form.getTitle().trim().length() > 100) {
            throw new IllegalArgumentException("제목은 100자까지 입력할 수 있습니다.");
        }
    }

    public Page<Post> findMyPosts(String username, int page) {
        PageRequest pageable = PageRequest.of(Math.max(page, 0), PAGE_SIZE, Sort.by(Sort.Direction.DESC, "id"));
        return postRepository.findByAuthor_Username(username, pageable);
    }

    public static final int PAGE_SIZE = 10;

    // [10주차] 단계 2 : 페이지 목록 + 검색 (검색어가 없으면 전체)
    public Page<Post> findPage(String keyword, int page, String type) {
        PageRequest pageable = PageRequest.of(Math.max(page, 0), PAGE_SIZE, Sort.by(Sort.Direction.DESC, "id"));
        if (keyword == null || keyword.isBlank()) {
            return postRepository.findAll(pageable);
        }
        if ("writer".equals(type)) {
            return postRepository.searchByWriter(keyword.trim(), pageable);
        }
        return postRepository.search(keyword.trim(), pageable);
    }
}
