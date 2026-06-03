package com.yanase.snsagent.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.yanase.snsagent.dto.SnsPostRequest;
import com.yanase.snsagent.dto.SnsPostResponse;
import com.yanase.snsagent.entity.SnsPost;
import com.yanase.snsagent.repository.SnsPostRepository;

@Service
public class SnsAgentService {

    private final SnsPostRepository snsPostRepository;

    public SnsAgentService(SnsPostRepository snsPostRepository) {
        this.snsPostRepository = snsPostRepository;
    }

    public SnsPostResponse generatePost(SnsPostRequest request) {

        SnsPostResponse response = new SnsPostResponse();

        response.setCaption(
                "【" + request.getSongTitle() + "】\n"
                + "ネオンの光みたいに、あなたの今日を少しだけ照らせますように。\n"
                + request.getVideoContent()
        );

        response.setTitle(
                request.getSongTitle() + " / Neon Pallet #shorts"
        );

        response.setFixedComment(
                "あなたはどのメンバーが気になりましたか？コメントで教えてください。"
        );

        response.setHashtags(
                "#NeonPallet #ネオパレ #AIアイドル #アイドル曲 #YouTubeShorts "
                + "#InstagramReels #" + request.getFeaturedMember()
        );

        response.setStoryIdea(
                "ストーリーズ案：\n"
                + "1枚目：「新曲ショート公開」\n"
                + "2枚目：「推しメンをコメントで教えて」\n"
                + "3枚目：「フル版もチェック」"
        );

        SnsPost snsPost = new SnsPost();
        snsPost.setSongTitle(request.getSongTitle());
        snsPost.setVideoContent(request.getVideoContent());
        snsPost.setPurpose(request.getPurpose());
        snsPost.setMood(request.getMood());
        snsPost.setFeaturedMember(request.getFeaturedMember());
        snsPost.setPlatform(request.getPlatform());

        snsPost.setGeneratedCaption(response.getCaption());
        snsPost.setGeneratedTitle(response.getTitle());
        snsPost.setGeneratedFixedComment(response.getFixedComment());
        snsPost.setGeneratedHashtags(response.getHashtags());
        snsPost.setGeneratedStoryIdea(response.getStoryIdea());

        snsPostRepository.save(snsPost);

        return response;
        
        
    }
    public List<SnsPost> findAllPosts() {
        return snsPostRepository.findAllByOrderByCreatedAtDesc();
    }
    public SnsPost findPostById(Long id) {
        return snsPostRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("投稿が見つかりません: " + id));
    }
}