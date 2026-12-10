package com.ssqm.portal.dao.interfaces;

import java.util.Optional;

import com.ssqm.portal.model.entities.RegrasInstitucionais;

public interface RegrasInstitucionaisDAO {
    Optional<RegrasInstitucionais> buscar();
    void salvarOuAtualizar(RegrasInstitucionais regras);
}
