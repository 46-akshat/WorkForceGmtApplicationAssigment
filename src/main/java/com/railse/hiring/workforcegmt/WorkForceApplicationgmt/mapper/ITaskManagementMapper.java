package com.railse.hiring.workforcegmt.WorkForceApplicationgmt.mapper;

import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.dto.TaskActivityDto;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.dto.TaskManagementDto;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.TaskActivity;
import com.railse.hiring.workforcegmt.WorkForceApplicationgmt.model.TaskManagement;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.factory.Mappers;
import java.util.List;


@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface ITaskManagementMapper {
    ITaskManagementMapper INSTANCE = Mappers.getMapper(ITaskManagementMapper.class);


    TaskManagementDto modelToDto(TaskManagement model);


    TaskManagement dtoToModel(TaskManagementDto dto);


    List<TaskManagementDto> modelListToDtoList(List<TaskManagement> models);

    TaskActivityDto activityModeltoDto(TaskActivity activity);
    List<TaskActivityDto> activityModelListToDtoList(List<TaskActivity> activities);
}
