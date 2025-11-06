package ucu.apps.lab82;

import java.util.List;

import org.springframework.stereotype.Service;

import ucu.apps.lab82.flower.Flower;

@Service
public class FlowerService {
    private final FlowerRepository flowerRepository;

    public FlowerService(FlowerRepository flowerRepository) {
        this.flowerRepository = flowerRepository;
    }

    public List<Flower> getAllFlowers() {
        return flowerRepository.findAll();
    }
    
    public Flower addFlower (Flower flower) {
        return flowerRepository.save(flower);
    }
}
