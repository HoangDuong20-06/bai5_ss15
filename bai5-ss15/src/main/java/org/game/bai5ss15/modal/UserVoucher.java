package org.game.bai5ss15.modal;

import jakarta.persistence.*;

@Entity
@Table(name = "user_voucher")
public class UserVoucher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Voucher voucher;

    public Long getId() { return id; }

    public User getUser() { return user; }

    public void setUser(User user) { this.user = user; }

    public Voucher getVoucher() { return voucher; }

    public void setVoucher(Voucher voucher) { this.voucher = voucher; }
}
