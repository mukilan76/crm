package com.crm.services;

import com.crm.models.FilterVo;
import com.crm.models.PageRequestVo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class QueryBuildingService {

    @PersistenceContext
    private EntityManager entityManager;

    private static final Map<String, String> mapColumns = populateMemberColumnsMap();

    private static HashMap<String, String> populateMemberColumnsMap() {
        HashMap<String, String> ColumnsMap = new HashMap<>();
        ColumnsMap.put("gender", " m.gender ");
        ColumnsMap.put("dob", " m.dob ");
        ColumnsMap.put("email", " m.email ");
        return ColumnsMap;
    }

    public void buildSelectClauseBuilder(StringBuilder selectClause, PageRequestVo vo) {
        selectClause.append("select m.memberId , gp.groupId , m.firstName , m.lastName , gp.groupName , m.phoneNumber , at.status , at.markedAt ");
//        if (!CollectionUtils.isEmpty(vo.getColumns())) {
//            for (String column : vo.getColumns()) {
//                selectClause.append(mapColumns.get(column));
//            }
//        }
    }

    public void buildFromClauseBuilder(StringBuilder fromClause) {
        fromClause.append("from attendance at ");
    }

    public void buildWhereClauseBuilder(StringBuilder whereClause, PageRequestVo vo, Map<String, Object> argumentsList) {
        whereClause.append(" members.active_flag = :activeFlag ");
        if (!CollectionUtils.isEmpty(vo.getFilters())) {
            List<FilterVo> filters = vo.getFilters();
            for (FilterVo e : filters) {
                if (StringUtils.isNotBlank(e.getFilterColumn()) && StringUtils.isNotBlank(e.getFilterColumnValue()) &&
                        StringUtils.isNotBlank(e.getDataType())) {
                    switch (e.getDataType()) {
                        case "string":
                            buildStringFilter(e, whereClause, argumentsList);
                            break;
                        case "Date":
                            buildStringFilter(e, whereClause, argumentsList);
                            break;

                    }

                }
            }
        }
    }

    private void buildStringFilter(FilterVo vo, StringBuilder whereClause, Map<String, Object> argumentsList) {
        whereClause.append("and " + mapColumns.get(vo.getFilterColumn()) + " = :" + vo.getFilterColumn() + "  ");
        argumentsList.put(vo.getFilterColumn(), vo.getFilterColumnValue());
    }

    public void buildAttendanceFilter(PageRequestVo vo, StringBuilder whereClause, Map<String, Object> argumentsList) {
        whereClause.append(" and at.status = :status ");
        String status = vo.isAttendanceFilter() ? "Y" : "N";
        argumentsList.put("status", status);
    }

    public void buildJoinClause(StringBuilder joinClause){
        joinClause.append("  join members m on at.member_id = m.member_id ");
    }

    private void buildDateFilter(FilterVo vo, StringBuilder whereClause, Map<String, Object> argumentsList) {
        whereClause.append("and " + mapColumns.get(vo.getFilterColumn()) + " = :" + vo.getFilterColumn() + "  ");
        argumentsList.put(vo.getFilterColumn(), vo.getFilterColumnValue());
    }

    private void buildStartDateAndEndDate(Timestamp markedAt, StringBuilder whereClause, Map<String, Object> argumentsList) {
        LocalDate date = markedAt.toLocalDateTime().toLocalDate();
        Timestamp startOfDay = Timestamp.valueOf(date.atStartOfDay());
        Timestamp endOfDay = Timestamp.valueOf(date.plusDays(1).atStartOfDay());
    }
    public Query getNativeQuery(String sql, Map<String, Object> argumentList) {
        try {
            Query nativeQuery = entityManager.createNativeQuery(sql);
            for (Map.Entry<String, Object> entry : argumentList.entrySet()) {
                nativeQuery.setParameter(entry.getKey(), entry.getValue());
            }
            return nativeQuery;
        } catch (RuntimeException ex) {
            handleRollback(sql);
            throw ex;
        }
    }

    private void handleRollback(String query) {
        var transaction = entityManager.getTransaction();
        if (transaction != null && transaction.isActive()) {
            transaction.setRollbackOnly();
        }
    }

    String query = "select m.member_id , m.first_name , m.last_name , m.phone_number ," + " at.status , " +
            "at.markedAt from attendance at join members m on at.member_id = m.member_id" +
            " where at.event_instance_id = :event_instance_id and m.active_flag = :activeFlag";
}

