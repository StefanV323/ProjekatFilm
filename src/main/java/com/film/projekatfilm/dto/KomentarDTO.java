package com.film.projekatfilm.dto;

import jakarta.validation.constraints.NotBlank;

public class KomentarDTO {

    @NotBlank(message = "Comment cant be empty")
    private String sadrzaj;

    private Integer postId;

    public String getSadrzaj() {
        return sadrzaj;
    }

    public void setSadrzaj(String sadrzaj) {
        this.sadrzaj = sadrzaj;
    }

    public Integer getPostId() {
        return postId;
    }

    public void setPostId(Integer postId) {
        this.postId = postId;
    }

}
