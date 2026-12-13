package com.docker.learn.mapper;

import com.docker.learn.dto.EmployeeDto;
import com.docker.learn.entity.Employee;
import io.micrometer.common.util.StringUtils;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EmployeeMapper {

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEmployeeFromDto(EmployeeDto dto, @MappingTarget Employee entity);

    EmployeeDto toDto(Employee employee);

    Employee toEntity(EmployeeDto employeeDto);

    List<EmployeeDto> toDtoList(List<Employee> employees);

    @Condition
    default boolean isNotBlank(String value) {
        return StringUtils.isNotBlank(value);
    }
}
