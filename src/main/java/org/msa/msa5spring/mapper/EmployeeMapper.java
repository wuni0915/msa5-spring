// package org.msa.msa5spring.mapper;
//
// import java.util.List;
//
// import org.apache.ibatis.annotations.Param;
// import org.msa.msa5spring.entity.Employee;
// import org.apache.ibatis.annotations.Mapper;
//
// @Mapper
// public interface EmployeeMapper {
//     // 1단계: 추상 메소드로 선언부만 작성 (인터페이스는 구현문을 가질 수 없다)
//     // 2단계: 상세 쿼리는 xml에 작성
//     List<Employee> pagination();
//     Employee findByPk(@Param("empid")Long id);
//     //마이바티스의 변수임  empId가(이름) 그리고 오른쪽으로 왼쪽에 넣겠다 라는 어노테이션
//     //sql인젝션 공격 떄문에 이렇게 해야된다?
// }

package org.msa.msa5spring.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.msa.msa5spring.entity.Employee;

import java.util.List;

@Mapper
public interface EmployeeMapper {
    List<Employee> pagination(@Param("limit") long limit, @Param("offset") long offset);
    Employee findByPk(@Param("empId") Long id);
}