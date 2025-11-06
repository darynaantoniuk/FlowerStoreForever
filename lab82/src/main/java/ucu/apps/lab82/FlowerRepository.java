package ucu.apps.lab82;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ucu.apps.lab82.flower.Flower;

@Repository
public interface FlowerRepository extends JpaRepository<Flower, Long> {
}
