package org.game.bai5ss15.repository;

import org.game.bai5ss15.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
