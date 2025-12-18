package com.gruposalinas.totalplay.domain.ports.out;

import java.util.Date;
import java.util.List;

import com.gruposalinas.totalplay.domain.models.FileUploadStatusModel;

public interface TotalplayRepository {
    boolean upsertFileStatus(FileUploadStatusModel model);
    List<FileUploadStatusModel> getFilesStatus(Date startOfDay, Date endOfDay);
}
