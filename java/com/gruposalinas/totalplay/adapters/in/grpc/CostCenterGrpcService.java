package com.gruposalinas.totalplay.adapters.in.grpc;

import java.util.List;
import java.util.stream.Collectors;

import com.google.protobuf.Any;
import com.gruposalinas.totalplay.domain.models.TransactionModel;
import com.gruposalinas.totalplay.domain.models.cost_center.CostCenterModel;
import com.gruposalinas.totalplay.domain.models.cost_center.CostCenterOperationModel;
import com.gruposalinas.totalplay.domain.models.cost_center.CostCenterPaginatedModel;
import com.gruposalinas.totalplay.infrastructure.constants.ImmutableValues;

import general.GenericResponse;
import general.Transaction;

import cost_center.CostCenterListResponse;
import cost_center.CostCenterResponse;
import cost_center.CostCenter;

public class CostCenterGrpcService {
    public static GenericResponse mapToGenericResponse(CostCenterPaginatedModel costCenterList) {
        List<CostCenterModel> costCenterResponseList = costCenterList.getCostCenters();
        List<CostCenterResponse> data = costCenterResponseList.stream().map(model -> {
            TransactionModel transactionModel = model.getTransaction();
            Transaction transaction = Transaction.newBuilder()
                .setId(transactionModel.getId())
                .setNombre(transactionModel.getName())
                .setAccion(transactionModel.getAction())
                .setFechaHora(transactionModel.getDateHour())
                .setFechaFinProceso(transactionModel.getProcessStartDate())
                .setFechaFinProceso(transactionModel.getProcessEndDate())
                .setEnviadoAVaricent(transactionModel.getSentToVaricent())
                .build();

            CostCenterOperationModel operationModel = model.getOperation();
            CostCenter costCenter = CostCenter.newBuilder()
                .setNumeroCentroCosto(operationModel.getCostCenterNumber())
                .setDistrito(operationModel.getDistrict())
                .setRegion(operationModel.getRegion())
                .setPlaza(operationModel.getPlaza())
                .build();
            

            return CostCenterResponse.newBuilder()
                .setTransaction(transaction)
                .setCostCenter(costCenter)
                .build();
        }).collect(Collectors.toList());

        CostCenterListResponse costCenterListResponse = CostCenterListResponse.newBuilder()
            .setTotal(costCenterList.getTotal())    
            .setPages(costCenterList.getPages())
            .addAllCostCenters(data)
            .build();
        
        return GenericResponse.newBuilder()
            .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
            .setCode(200)
            .setData(Any.pack(costCenterListResponse))
            .build();
    }
}
