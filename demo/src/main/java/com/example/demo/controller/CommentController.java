package com.example.demo.controller;

import java.security.Principal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.service.CommentService;

@Controller // 댓글 컨트롤러 : 처리 후 글 상세 화면으로 리다이렉트
@RequestMapping("/board/{postId}/comments") // 댓글은 글 하위 리소스이므로 URL도 글 경로 하위로 설정
public class CommentController {
    @Autowired
    CommentService commentService;

    @PostMapping // 댓글 쓰기 : POST /board/3/comments (로그인 필요)
    public String write(@PathVariable Long postId,
                        @RequestParam(defaultValue = "") String content,
                        Principal principal) {
        try {
            commentService.write(postId, content, principal.getName());
            return "redirect:/board/" + postId + "#comments"; // 댓글 위치로
        } catch (IllegalArgumentException e) { // 빈 댓글, 500자 초과
            return "redirect:/board/" + postId + "?commentError#comments";
        }
    }

   @PostMapping("/{id}/delete") // 댓글 삭제 : POST /board/3/comments/7/delete
    public String delete(@PathVariable Long postId, @PathVariable Long id) {
        commentService.delete(id);
        return "redirect:/board/" + postId + "?commentDeleted#comments";
    } 
}