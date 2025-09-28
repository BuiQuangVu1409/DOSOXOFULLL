package com.example.doxoso.service;

import com.example.doxoso.model.Bet;
//import com.example.doxoso.model.SoNguoiChoi;?
import com.example.doxoso.repository.BetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BetService {
    @Autowired
    private BetRepository betRepository;

    public BetService(BetRepository betRepository) {
        this.betRepository = betRepository;
    }

    public Bet getSoNguoiChoiById(Long id) {
        return betRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy số người chơi với id: " + id));
    }
    public List<Bet> getSoNguoiChoiByPlayerId(Long playerId) {
        List<Bet> list = betRepository.findByPlayerId(playerId);
        if (list.isEmpty()) {
            throw new RuntimeException("Không tìm thấy số người chơi với playerId: " + playerId);
        }
        return list;
    }

}
