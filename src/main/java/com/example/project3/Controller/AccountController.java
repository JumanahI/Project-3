package com.example.project3.Controller;

import com.example.project3.Api.ApiResponse;
import com.example.project3.Model.Account;
import com.example.project3.Model.User;
import com.example.project3.Service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping("/get")
    public ResponseEntity<?> getAccounts(){
        return ResponseEntity.status(200).body(accountService.getAccounts());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAccount(@AuthenticationPrincipal User user , @RequestBody @Valid Account account){
        accountService.addAccount(user.getCustomer().getId(), account);
        return ResponseEntity.status(200).body(new ApiResponse("Account added successfully"));
    }

    @PutMapping("/update/{account_id}")
    public ResponseEntity<?> updateAccount(@AuthenticationPrincipal User user ,@PathVariable Integer account_id , @RequestBody @Valid Account account ){
        accountService.updateAccount(user.getCustomer().getId(),account_id,account);
        return ResponseEntity.status(200).body(new ApiResponse("Account updated successfully"));
    }

    @DeleteMapping("/delete/{account_id}")
    public ResponseEntity<?> deleteAccount(@AuthenticationPrincipal User user ,@PathVariable Integer account_id){
        accountService.deleteAccount(user.getCustomer().getId(),account_id);
        return ResponseEntity.status(200).body(new ApiResponse("Account deleted successfully"));
    }

    @PutMapping("/activate-account/{account_id}")
    public ResponseEntity<?> activateAccount(@AuthenticationPrincipal User user, @PathVariable Integer account_id){
        accountService.activateAccount(user.getCustomer().getId(), account_id);
        return ResponseEntity.status(200).body(new ApiResponse("Account activated successfully"));
    }

    @GetMapping("/view-account-details/{account_id}")
    public ResponseEntity<?> viewAccountDetails(@AuthenticationPrincipal User user, @PathVariable Integer account_id){
        return ResponseEntity.status(200).body(accountService.viewAccountDetails(user.getCustomer().getId(), account_id));
    }

    @GetMapping("/get-my-accounts")
    public ResponseEntity<?> getMyAccounts(@AuthenticationPrincipal User user){
        return ResponseEntity.status(200).body(accountService.getMyAccounts(user.getCustomer().getId()));
    }

    @PutMapping("/transfer-funds/{accountOne_id}/{accountTwo_id}/{amount}")
    public ResponseEntity<?> transferFunds(@AuthenticationPrincipal User user,@PathVariable Integer accountOne_id,@PathVariable Integer accountTwo_id,@PathVariable Integer amount){
        accountService.transferFunds(user.getCustomer().getId(),accountOne_id,accountTwo_id,amount);
        return ResponseEntity.status(200).body(new ApiResponse("Funds transfer successfully"));
    }

    @PutMapping("/deposit/{account_id}/{amount}")
    public ResponseEntity<?> deposit(@AuthenticationPrincipal User user,@PathVariable Integer account_id,@PathVariable Integer amount){
        accountService.deposit(user.getCustomer().getId(),account_id,amount);
        return ResponseEntity.status(200).body(new ApiResponse("deposit success"));
    }

    @PutMapping("/withdraw/{account_id}/{amount}")
    public ResponseEntity<?> withdraw(@AuthenticationPrincipal User user,@PathVariable Integer account_id,@PathVariable Integer amount){
        accountService.withdraw(user.getCustomer().getId(),account_id,amount);
        return ResponseEntity.status(200).body(new ApiResponse("withdraw success"));
    }

    @PutMapping("/block-account/{account_id}")
    public ResponseEntity<?> blockAccount(@AuthenticationPrincipal User user,@PathVariable Integer account_id){
        accountService.blockAccount(user.getCustomer().getId(),account_id);
        return ResponseEntity.status(200).body(new ApiResponse("Account blocked successfully"));
    }

}
