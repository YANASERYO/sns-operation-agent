package com.yanase.snsagent.service;

import org.springframework.stereotype.Service;

import com.yanase.snsagent.dto.SnsPostRequest;
import com.yanase.snsagent.dto.SnsPostResponse;

@Service
public class SnsAgentService {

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

        return response;
    }
}