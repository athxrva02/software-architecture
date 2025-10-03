package com.group24.controller;

import com.group24.dto.VerificationRequestDTO;
import com.group24.service.verifications.core.VerificationService;
import com.group24.utils.CommonResponse;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import static com.group24.utils.Constants.ERROR;
import static com.group24.utils.Constants.SUCCESS;

@RestController
@RequestMapping("/verify")
@Log4j2
public class VerificationController {

    @Autowired
    private VerificationService verificationService;

    @GetMapping("/{providerId}")
    public CommonResponse verify(@PathVariable String providerId) {
        try {
            return new CommonResponse(SUCCESS, verificationService.getVerificationStatus(providerId), "Status fetched successfully");
        } catch (Exception e) {
            log.error(e.getMessage());
            return new CommonResponse(ERROR, e.getMessage(), "Status fetched failed");
        }
    }

    @PostMapping()
    public CommonResponse verify(@RequestBody VerificationRequestDTO verificationRequestDTO) {
        try {
            return new CommonResponse(SUCCESS, verificationService.verify(verificationRequestDTO), "Verification process completed.");
        } catch (Exception e) {
            log.error("Error in verification process: {}", e.getMessage(), e);
            return new CommonResponse(ERROR, null, "Error occurred while verifying provider: " + e.getMessage());
        }
    }

    @DeleteMapping("/{provider_id}")
    public CommonResponse delete(@PathVariable String provider_id) {
        try {
            verificationService.delete(provider_id);
            return new CommonResponse(SUCCESS, null , "Provider verification deleted successfully.");
        } catch (Exception e) {
            log.error("Error in deleting verification process: {}", e.getMessage(), e);
            return new CommonResponse(ERROR, null, "Error occurred while deleting provider: " + e.getMessage());
        }
    }
}
