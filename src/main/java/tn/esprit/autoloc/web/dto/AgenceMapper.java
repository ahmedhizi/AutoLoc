package tn.esprit.autoloc.web.dto;

import org.mapstruct.Mapper;
import tn.esprit.autoloc.domain.Agence;

import java.util.List;

@Mapper(componentModel = "spring")

public interface AgenceMapper {
    AgenceDTO toDTO(Agence agence);
    Agence fromDTO(AgenceDTO agenceDTO);

    List<AgenceDTO> toDTOList(Agence agence);
    List<Agence> fromDTOList(AgenceDTO agenceDTO);
}
