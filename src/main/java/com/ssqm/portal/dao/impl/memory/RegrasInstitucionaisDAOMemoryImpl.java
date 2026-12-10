
package com.ssqm.portal.dao.impl.memory;

import java.util.Optional;

import com.ssqm.portal.dao.interfaces.RegrasInstitucionaisDAO;
import com.ssqm.portal.model.entities.RegrasInstitucionais;

public class RegrasInstitucionaisDAOMemoryImpl implements RegrasInstitucionaisDAO {

    private RegrasInstitucionais regrasAtuais;

    @Override
    public Optional<RegrasInstitucionais> buscar() {
        return Optional.ofNullable(regrasAtuais);
    }

    @Override
    public void salvarOuAtualizar(RegrasInstitucionais regras) {
        if (regras == null) {
            throw new IllegalArgumentException("As regras institucionais não podem ser nulas.");
        }

        regrasAtuais = regras;
    }
}
