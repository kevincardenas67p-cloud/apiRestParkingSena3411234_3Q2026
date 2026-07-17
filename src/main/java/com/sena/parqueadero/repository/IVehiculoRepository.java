package com.sena.parqueadero.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import com.sena.parqueadero.model.Vehiculo;

import jakarta.persistence.LockModeType;

public interface IVehiculoRepository extends JpaRepository<Vehiculo, Long> {
	Optional<Vehiculo> findByPlaca(String placa);

	boolean existsByPlaca(String placa);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("SELECT V FROM vehiculo V WHERE v.placa = : placa")
	Optional<Vehiculo> findPlacaForUpdate(String placa);

}
