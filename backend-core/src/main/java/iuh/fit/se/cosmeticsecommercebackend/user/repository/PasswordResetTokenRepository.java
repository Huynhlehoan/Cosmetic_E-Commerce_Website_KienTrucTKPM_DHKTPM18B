package iuh.fit.se.cosmeticsecommercebackend.user.repository;

import iuh.fit.se.cosmeticsecommercebackend.user.Account;
import iuh.fit.se.cosmeticsecommercebackend.user.PasswordResetToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PasswordResetTokenRepository extends JpaRepository<PasswordResetToken, Long> {

    Optional<PasswordResetToken> findByToken(String token);

    // Phương thức này CẦN nhận Account Entity để tìm kiếm và xóa Token cũ của nó.
    void deleteByAccount(Account account);

    Optional<PasswordResetToken> findByAccount(Account account);

}