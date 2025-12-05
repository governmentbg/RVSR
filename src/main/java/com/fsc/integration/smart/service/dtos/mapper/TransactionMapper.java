package com.fsc.integration.smart.service.dtos.mapper;

import com.fsc.integration.smart.service.dtos.transaction.TransactionDto;
import com.fsc.integration.smart.service.transaction.Transaction;
import org.mapstruct.CollectionMappingStrategy;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.NullValueCheckStrategy;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Mapper(componentModel = "spring",
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        collectionMappingStrategy = CollectionMappingStrategy.ADDER_PREFERRED,
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
public interface TransactionMapper {

    @Named("parseToLocalDate")
    static LocalDate parseToLocalDate(String date) {
        String substring = date.substring(0,10);
        return LocalDate.parse(substring, DateTimeFormatter.ISO_LOCAL_DATE);
    }

    @Mapping(target = "buyerBirthDate", source = "buyerBirthDate", qualifiedByName = "parseToLocalDate")
    @Mapping(target = "buyerRepresentativeBirthDate", source = "buyerRepresentativeBirthDate", qualifiedByName = "parseToLocalDate")
    @Mapping(target = "sellerBirthDate", source = "sellerBirthDate", qualifiedByName = "parseToLocalDate")
    @Mapping(target = "sellerRepresentativeBirthDate", source = "sellerRepresentativeBirthDate", qualifiedByName = "parseToLocalDate")
    @Mapping(target = "optionTypeByDate", source = "optionTypeByDate", qualifiedByName = "parseToLocalDate")
    @Mapping(target = "maturityDate", source = "maturityDate", qualifiedByName = "parseToLocalDate")
    @Mapping(target = "expirationDate", source = "expirationDate", qualifiedByName = "parseToLocalDate")
    TransactionDto transactionsToTransactionDtoList(Transaction transactions);

    List<TransactionDto> transactionsToTransactionDtoList(List<Transaction> transactions);
}