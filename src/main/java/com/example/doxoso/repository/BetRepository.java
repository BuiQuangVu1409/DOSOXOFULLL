package com.example.doxoso.repository;

import com.example.doxoso.model.Bet;
import com.example.doxoso.model.Bet;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BetRepository extends JpaRepository<Bet, Long> {

        // 2 dòng dưới vốn có sẵn từ JpaRepository, có thể bỏ, nhưng giữ cũng không sao:
        List<Bet> findAll();
        Optional<Bet> findById(Long id);

        // Nếu entity SoNguoiChoi có field playerId (Long)
        List<Bet> findByPlayerId(Long playerId);

        // Hoặc nếu quan hệ @ManyToOne Player -> SoNguoiChoi.player
        List<Bet> findByPlayer_Id(Long playerId);

        // Giảm N+1: eager fetch player khi lấy toàn bộ
        @EntityGraph(attributePaths = "player")
        @Query("select s from Bet s")
        List<Bet> findAllWithPlayer();

        // Lấy theo player trong khoảng ngày (giả sử field là 'ngay' kiểu LocalDate)
        @EntityGraph(attributePaths = "player")
        List<Bet> findByPlayer_IdAndNgayBetween(Long playerId, LocalDate from, LocalDate to);

        // Lấy đúng 1 ngày
        List<Bet> findByPlayerIdAndNgay(Long playerId, LocalDate ngay);
        List<Bet> findByNgay(LocalDate ngay);


        // Tối ưu: lấy trực tiếp danh sách playerId trong ngày (không tải hết sổ)
        @Query("select distinct s.player.id from Bet s where s.ngay = :ngay")
        List<Long> findDistinctPlayerIdsByNgay(@Param("ngay") LocalDate ngay);

        List<Bet> findByPlayer_IdAndNgay(Long playerId, LocalDate ngay);
}
