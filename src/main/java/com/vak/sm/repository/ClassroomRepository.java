package com.vak.sm.repository;
import com.vak.sm.model.Classroom;
import com.vak.sm.model.RoomType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public interface ClassroomRepository extends JpaRepository<Classroom, Long> {
  Optional<Classroom> findByRoomNumber(String roomNumber);
  boolean existsByRoomNumber(String roomNumber);
  List<Classroom> findByBuilding(String building);
  List<Classroom> findByRoomType(RoomType roomType);
  long countByRoomType(RoomType roomType);
}