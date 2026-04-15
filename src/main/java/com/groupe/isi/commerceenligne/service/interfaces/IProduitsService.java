package com.groupe.isi.commerceenligne.service.interfaces;

import com.groupe.isi.commerceenligne.dto.ProduitsDto;

public interface IProduitService {
    ProduitsDto createProduit(ProduitsDto produitsDto);

    ProduitsDto updateProduit(ProduitsDto produitsDto);

    boolean deleteProduit(String ref);

    ProduitsDto findProduitByRef(String ref);
    

}
