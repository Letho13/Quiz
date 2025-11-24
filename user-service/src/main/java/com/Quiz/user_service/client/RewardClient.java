package com.Quiz.user_service.client;


import com.Quiz.user_service.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "reward-service", url = "${gateway.url}/REWARD-SERVICE", configuration = FeignConfig.class)
public interface RewardClient {

    /**
     * Supprime tous les scores et récompenses associés à un utilisateur.
     * Cette méthode sera appelée par le service utilisateur après sa suppression.
     */

    @DeleteMapping("/api/score/delete-by-user/{userId}")
    void deleteScoresByUserId(@PathVariable("userId") Integer userId);
}


