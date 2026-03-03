package com.st.school.repositories;

import com.st.school.models.EstudanteModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstudanteRepository extends JpaRepository<EstudanteModel,Long> {
}
