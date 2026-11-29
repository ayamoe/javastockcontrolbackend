package com.example.stockcontrol.dto.resquestdto;
import java.time.LocalDate;
public record RequestAssignment(
    Long itemId,
    int AssignId,
    int userId,
    int quantity,
    int fromDeptId,
    int toDeptId,
    LocalDate date,
    String transferUser,
    String receiveUser,
    String type,
    String remarks){

}
