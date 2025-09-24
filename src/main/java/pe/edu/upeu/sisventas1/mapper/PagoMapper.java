package pe.edu.upeu.sisventas1.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import pe.edu.upeu.sisventas1.dto.PagoDTO;
import pe.edu.upeu.sisventas1.entity.PagoEntity;

@Mapper(componentModel = "spring")
public interface PagoMapper {
    PagoMapper INSTANCE = Mappers.getMapper(PagoMapper.class);

    @Mapping(source = "venta.id", target = "ventaId")
    PagoDTO pagoToPagoDTO(PagoEntity pago);

    @Mapping(source = "ventaId", target = "venta.id")
    PagoEntity pagoDTOToPago(PagoDTO pagoDTO);
}
