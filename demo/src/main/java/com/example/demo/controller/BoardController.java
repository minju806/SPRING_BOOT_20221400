package com.example.demo.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;

import com.example.demo.model.domain.Post;
import com.example.demo.model.dto.PostForm;
import com.example.demo.model.service.PostService;
import com.example.demo.model.service.CommentService;

@Controller
@RequestMapping("/board")
public class BoardController {

    @Autowired
    private PostService postService;

    @Autowired // ① 필드 추가 (postService 아래)
    CommentService commentService;

    // 게시판 목록
    @GetMapping // 목록 : GET /board?page=0&keyword=스프링 (누구나)
    public String list(@RequestParam(defaultValue = "0") int page,
                    @RequestParam(required = false) String keyword,
                    @RequestParam(defaultValue = "all") String type,
                    Model model) {
        Page<Post> posts = postService.findPage(keyword, page, type);
        model.addAttribute("posts", posts.getContent());
        model.addAttribute("page", posts);
        model.addAttribute("keyword", keyword);
        model.addAttribute("type", type);
        return "board/list";
    }

    // 글쓰기 화면
    @GetMapping("/write")
    public String writeForm() {
        return "board/form";
    }

    // 글 저장
    @PostMapping("/write")
    public String write(PostForm postForm, Principal principal, Model model) {
        try {
            Post post = postService.write(postForm, principal.getName());
            return "redirect:/board/" + post.getId();
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            return "board/form";
        }
    }

    // 상세 : GET /board/3 (누구나)
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Post post = postService.read(id);
        model.addAttribute("post", post);
        model.addAttribute("comments", commentService.findByPost(post)); // ② 댓글 목록 → 화면에 댓글 영역
        return "board/detail";
    }

    // 수정 화면에 기존 제목과 내용 표시
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Post post = postService.findForEdit(id);

        PostForm postForm = new PostForm();
        postForm.setTitle(post.getTitle());
        postForm.setContent(post.getContent());

        model.addAttribute("postForm", postForm);
        model.addAttribute("postId", id);
        return "board/form";
    }

    // 수정한 내용 저장
    @PostMapping("/{id}/edit")
    public String edit(@PathVariable Long id, PostForm postForm, Model model) {
        try {
            postService.edit(id, postForm);
            return "redirect:/board/" + id;
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("postId", id);
            return "board/form";
        }
    }

    // 글 삭제 후 목록으로 이동
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        try {
            postService.delete(id);
            return "redirect:/board?deleted";
        } catch (IllegalStateException e) {
            return "redirect:/board/" + id + "?deleteError";
        }
    }

    @GetMapping("/my")
    public String myPosts(Principal principal,
                          @RequestParam(defaultValue = "0") int page,
                          Model model) {
        Page<Post> posts = postService.findMyPosts(principal.getName(), page);
        model.addAttribute("posts", posts.getContent());
        model.addAttribute("page", posts);
        model.addAttribute("pageUrl", "/board/my");
        model.addAttribute("listTitle", "내가 쓴 글");
        return "board/list";
    }
}