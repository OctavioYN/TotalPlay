package com.gruposalinas.totalplay.adapters.in.grpc;

import com.google.protobuf.Any;
import com.google.protobuf.Empty;
import com.gruposalinas.totalplay.domain.models.CatalogRoutesModel;
import com.gruposalinas.totalplay.domain.models.FileUploadStatusModel;
import com.gruposalinas.totalplay.domain.models.account_status.AccountStatusPaginatedModel;
import com.gruposalinas.totalplay.domain.models.payments.PaymentsPaginated;
import com.gruposalinas.totalplay.domain.models.promotions.PromotionsPaginatedModel;
import com.gruposalinas.totalplay.domain.models.sales.SalesPaginatedModel;
import com.gruposalinas.totalplay.domain.models.sales_complement.SalesComplementPaginatedModel;
import com.gruposalinas.totalplay.domain.models.service_promotions.ServicePromotionsPaginatedModel;

import com.gruposalinas.totalplay.domain.services.AccountStatusService;
import com.gruposalinas.totalplay.domain.services.PaymentsService;
import com.gruposalinas.totalplay.domain.services.PromotionsService;
import com.gruposalinas.totalplay.domain.services.SalesComplementService;
import com.gruposalinas.totalplay.domain.services.SalesService;
import com.gruposalinas.totalplay.domain.services.ServicePromotionsService;
import com.gruposalinas.totalplay.domain.services.TotalplayService;

import com.gruposalinas.totalplay.infrastructure.constants.ImmutableValues;

import account_status.DeleteAccountStatusResponse;
import cost_center.DeleteCostCenterResponse;
import employees.DeleteEmployeesResponse;
import external_template.DeleteExternalTemplateResponse;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.gruposalinas.totalplay.domain.models.cost_center.CostCenterPaginatedModel;
import com.gruposalinas.totalplay.domain.models.employees.EmployeesPaginatedModel;
import com.gruposalinas.totalplay.domain.models.external_template.ExternalTemplatePaginatedModel;

import com.gruposalinas.totalplay.domain.services.CostCenterService;
import com.gruposalinas.totalplay.domain.services.EmployeesService;
import com.gruposalinas.totalplay.domain.services.ExternalTemplateService;

import io.grpc.stub.StreamObserver;
import payments.DeletePaymentsResponse;
import promotions.DeletePromotionsResponse;
import sales.DeleteSalesResponse;
import sales_complement.DeleteSalesComplementResponse;

import general.PaginationGenericRequest;
import general.DeleteGenericRequest;
import general.ExportGenericRequest;
import general.GenericResponse;

import service_promotions.DeleteServicePromotionsResponse;
import totalplay.CatalogRoutes;
import totalplay.CatalogRoutesResponseList;
import totalplay.FilesStatus;
import totalplay.FilesStatusResponseList;
import totalplay.TotalplayServiceGrpc;

@Component
public class TotalplayGrpcService extends TotalplayServiceGrpc.TotalplayServiceImplBase {
  private final TotalplayService totalplayService;
  private final CostCenterService costCenterService;
  private final PaymentsService paymentsService;
  private final AccountStatusService accountStatusService;
  private final ExternalTemplateService externalTemplateService;
  private final SalesComplementService salesComplementService;
  private final EmployeesService employeesService;
  private final ServicePromotionsService servicePromotionsService;
  private final SalesService salesService;
  private final PromotionsService promotionsService;

  public TotalplayGrpcService(
    TotalplayService totalplayService, CostCenterService costCenterService, PaymentsService paymentsService,
    AccountStatusService accountStatusService, ExternalTemplateService externalTemplateService,
    SalesComplementService salesComplementService, EmployeesService employeesService,
    ServicePromotionsService servicePromotionsService, SalesService salesService, PromotionsService promotionsService
  ) {
    this.totalplayService = totalplayService;
    this.costCenterService = costCenterService;
    this.paymentsService = paymentsService;
    this.accountStatusService = accountStatusService;
    this.externalTemplateService = externalTemplateService;
    this.salesComplementService = salesComplementService;
    this.employeesService = employeesService;
    this.servicePromotionsService = servicePromotionsService;
    this.salesService = salesService;
    this.promotionsService = promotionsService;
  }

  @Override
  public void getCatalogRoutes(Empty request, StreamObserver<GenericResponse> observer){
    List<CatalogRoutesModel> catalogRoutesList = totalplayService.getCatalogRoutes();
    List<CatalogRoutes> protoList = catalogRoutesList.stream()
      .map(model -> CatalogRoutes.newBuilder()
        .setTitle(model.getTitle())
        .setPath(model.getPath())
        .build())
      .toList();

    CatalogRoutesResponseList responseList = CatalogRoutesResponseList.newBuilder()
      .addAllCatalogRoutes(protoList)
      .build();

    GenericResponse response = GenericResponse.newBuilder()
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setCode(200)
      .setData(Any.pack(responseList))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void getFilesStatus(ExportGenericRequest request, StreamObserver<GenericResponse> responseObserver) {
    List<FileUploadStatusModel> files = totalplayService.getFilesStatus(request);
    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    List<FilesStatus> data = files.stream().map(model -> {
      return FilesStatus.newBuilder()
        .setId(model.getId().toString())
        .setFileName(model.getFileName())
        .setStatus(model.getStatus())
        .setCreatedAt(formatter.format(model.getCreatedAt()))
        .setUpdatedAt(formatter.format(model.getUpdatedAt()))
        .build();
    }).collect(Collectors.toList());
          
    FilesStatusResponseList listResponse = FilesStatusResponseList.newBuilder()
      .addAllFilesStatus(data).build();

    GenericResponse response = GenericResponse.newBuilder()
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setCode(200)
      .setData(Any.pack(listResponse))
      .build();

    responseObserver.onNext(response);
    responseObserver.onCompleted();
  }

  @Override
  public void getCostCenter(PaginationGenericRequest request, StreamObserver<GenericResponse> responseObserver) {
    CostCenterPaginatedModel costCenterList = costCenterService.getCostCenter(request);
    GenericResponse response = CostCenterGrpcService.mapToGenericResponse(costCenterList);

    responseObserver.onNext(response);
    responseObserver.onCompleted();
  }

  @Override
  public void getPayments(PaginationGenericRequest request, StreamObserver<GenericResponse> observer){
    PaymentsPaginated paginatedList = paymentsService.getPayments(request);
    GenericResponse response = PaymentsGrpcService.mapToPaymentsResponse(paginatedList);

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void getAccountStatus(PaginationGenericRequest request, StreamObserver<GenericResponse> observer){
    AccountStatusPaginatedModel paginatedList = accountStatusService.getAccountStatus(request);
    GenericResponse response = AccountStatusGrpcService.mapToAccountStatusResponse(paginatedList);

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void getExternalTemplate(PaginationGenericRequest request, StreamObserver<GenericResponse> observer){
    ExternalTemplatePaginatedModel paginatedList = externalTemplateService.getExternalStaff(request);
    GenericResponse response = ExternalTemplateGrpcService.mapToExternalStaffResponse(paginatedList);

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void getSalesComplement(PaginationGenericRequest request, StreamObserver<GenericResponse> observer){
    SalesComplementPaginatedModel paginatedList = salesComplementService.getSalesComplement(request);
    GenericResponse response = SalesComplementGrpcService.mapToSalesComplementResponse(paginatedList);

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void getEmployees(PaginationGenericRequest request, StreamObserver<GenericResponse> observer){
    EmployeesPaginatedModel paginatedList = employeesService.getEmployees(request);
    GenericResponse response = EmployeesGrpcService.matToEmployeesResponse(paginatedList);

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void getServicePromotions(PaginationGenericRequest request, StreamObserver<GenericResponse> observer){
    ServicePromotionsPaginatedModel paginatedList = servicePromotionsService.getServicePromotions(request);
    GenericResponse response = ServicePromotionsGrpcService.mapToServicePromotionsResponse(paginatedList);

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void getSales(PaginationGenericRequest request, StreamObserver<GenericResponse> observer){
    SalesPaginatedModel paginatedList = salesService.getSales(request);
    GenericResponse response = SalesGrpcService.mapToSalesResponse(paginatedList);

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void getPromotions(PaginationGenericRequest request, StreamObserver<GenericResponse> observer){
    PromotionsPaginatedModel paginatedList = promotionsService.getPromotions(request);
    GenericResponse response = PromotionsGrpcService.mapToPromotions(paginatedList);

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void deleteCostCenter(DeleteGenericRequest request, StreamObserver<GenericResponse> observer) {
    long totalDeleted = costCenterService.deleteCostCenter(request);

    DeleteCostCenterResponse data = DeleteCostCenterResponse.newBuilder()
      .setTotalDeleted(totalDeleted)
      .build();

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(200)
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setData(Any.pack(data))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void deletePayments(DeleteGenericRequest request, StreamObserver<GenericResponse> observer) {
    long totalDeleted = paymentsService.deletePayments(request);

    DeletePaymentsResponse data = DeletePaymentsResponse.newBuilder()
      .setTotalDeleted(totalDeleted)
      .build();

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(200)
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setData(Any.pack(data))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void deleteAccountStatus(DeleteGenericRequest request, StreamObserver<GenericResponse> observer) {
    long totalDeleted = accountStatusService.deleteAccountStatus(request);

    DeleteAccountStatusResponse data = DeleteAccountStatusResponse.newBuilder()
      .setTotalDeleted(totalDeleted)
      .build();

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(200)
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setData(Any.pack(data))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void deleteExternalStaff(DeleteGenericRequest request, StreamObserver<GenericResponse> observer) {
    long totalDeleted = externalTemplateService.deleteExternalTemplate(request);

    DeleteExternalTemplateResponse data = DeleteExternalTemplateResponse.newBuilder()
      .setTotalDeleted(totalDeleted)
      .build();

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(200)
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setData(Any.pack(data))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void deleteSalesComplement(DeleteGenericRequest request, StreamObserver<GenericResponse> observer){
    long totalDeleted = salesComplementService.deleteSalesComplement(request);

    DeleteSalesComplementResponse data = DeleteSalesComplementResponse.newBuilder()
      .setTotalDeleted(totalDeleted)
      .build();

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(200)
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setData(Any.pack(data))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void deleteEmployees(DeleteGenericRequest request, StreamObserver<GenericResponse> observer){
    long totalDeleted = employeesService.deleteEmployees(request);

    DeleteEmployeesResponse data = DeleteEmployeesResponse.newBuilder()
      .setTotalDeleted(totalDeleted)
      .build();

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(200)
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setData(Any.pack(data))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void deleteServicePromotion(DeleteGenericRequest request, StreamObserver<GenericResponse> observer){
    long totalDeleted = servicePromotionsService.deleteServicePromotions(request);

    DeleteServicePromotionsResponse data = DeleteServicePromotionsResponse.newBuilder()
      .setTotalDeleted(totalDeleted)
      .build();

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(200)
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setData(Any.pack(data))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void deleteSales(DeleteGenericRequest request, StreamObserver<GenericResponse> observer){
    long totalDeleted = salesService.deleteSales(request);

    DeleteSalesResponse data = DeleteSalesResponse.newBuilder()
      .setTotalDeleted(totalDeleted)
      .build();

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(200)
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setData(Any.pack(data))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void deletePromotions(DeleteGenericRequest request, StreamObserver<GenericResponse> observer){
    long totalDeleted = promotionsService.deletePromotions(request);

    DeletePromotionsResponse data = DeletePromotionsResponse.newBuilder()
      .setTotalDeleted(totalDeleted)
      .build();

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(200)
      .setMessage(ImmutableValues.MESSAGE_SUCCESSFUL_RESPONSE)
      .setData(Any.pack(data))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void exportCostCenter(ExportGenericRequest request, StreamObserver<GenericResponse> observer){
    costCenterService.export(request);

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(202)
      .setMessage(ImmutableValues.MESSAGE_PROCESS_RESPONSE)
      .setData(Any.pack(Empty.getDefaultInstance()))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void exportPayments(ExportGenericRequest request, StreamObserver<GenericResponse> observer){
    paymentsService.export(request);

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(202)
      .setMessage(ImmutableValues.MESSAGE_PROCESS_RESPONSE)
      .setData(Any.pack(Empty.getDefaultInstance()))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void exportAccountStatus(ExportGenericRequest request, StreamObserver<GenericResponse> observer){
    accountStatusService.export(request);

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(202)
      .setMessage(ImmutableValues.MESSAGE_PROCESS_RESPONSE)
      .setData(Any.pack(Empty.getDefaultInstance()))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void exportExternalTemplate(ExportGenericRequest request, StreamObserver<GenericResponse> observer){
    externalTemplateService.export(request);

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(202)
      .setMessage(ImmutableValues.MESSAGE_PROCESS_RESPONSE)
      .setData(Any.pack(Empty.getDefaultInstance()))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void exportSalesComplement(ExportGenericRequest request, StreamObserver<GenericResponse> observer){
    salesComplementService.export(request);

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(202)
      .setMessage(ImmutableValues.MESSAGE_PROCESS_RESPONSE)
      .setData(Any.pack(Empty.getDefaultInstance()))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void exportEmployees(ExportGenericRequest request, StreamObserver<GenericResponse> observer){
    employeesService.export(request);

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(202)
      .setMessage(ImmutableValues.MESSAGE_PROCESS_RESPONSE)
      .setData(Any.pack(Empty.getDefaultInstance()))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void exportServicePromotions(ExportGenericRequest request, StreamObserver<GenericResponse> observer){
    servicePromotionsService.export(request);

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(202)
      .setMessage(ImmutableValues.MESSAGE_PROCESS_RESPONSE)
      .setData(Any.pack(Empty.getDefaultInstance()))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void exportSales(ExportGenericRequest request, StreamObserver<GenericResponse> observer){
    salesService.export(request);

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(202)
      .setMessage(ImmutableValues.MESSAGE_PROCESS_RESPONSE)
      .setData(Any.pack(Empty.getDefaultInstance()))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }

  @Override
  public void exportPromotions(ExportGenericRequest request, StreamObserver<GenericResponse> observer){
    promotionsService.export(request);

    GenericResponse response = GenericResponse.newBuilder()
      .setCode(202)
      .setMessage(ImmutableValues.MESSAGE_PROCESS_RESPONSE)
      .setData(Any.pack(Empty.getDefaultInstance()))
      .build();

    observer.onNext(response);
    observer.onCompleted();
  }
}
