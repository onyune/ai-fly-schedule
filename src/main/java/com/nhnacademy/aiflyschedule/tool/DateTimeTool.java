package com.nhnacademy.aiflyschedule.tool;

import java.time.LocalDate;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class DateTimeTool {

    @Tool(description = "상대적 날짜를 실제 날짜(YYYY-MM-DD)로 변환합니다. "+ "'내일', '모레', '일주일 뒤' 등을 지원합니다.")
    public String parseDate(
            @ToolParam (description = "상대적 날짜 표현 (예: 내일, 모레, 3일 뒤)") String relativeDate){
        LocalDate today = LocalDate.now();

        return switch (relativeDate) {
            case "내일" -> today.plusDays(1).toString();
            case "모레" -> today.plusDays(2).toString();
            case "글피" -> today.plusDays(3).toString();
            default -> {
                if (relativeDate.contains("일 뒤")) {
                    int days = Integer.parseInt(relativeDate.replaceAll("[^0-9]", ""));
                    yield today.plusDays(days).toString();
                }
                yield today.toString();
            } // 스위치 화살표 문법을 쓸 때 코드가 한 줄이면 그냥 쓰고 여러줄 이라서 중괄호를 열었다면 마지막에 결과값을 내보낼 때 무조건 yield를 써야함
            // 스위치 구문의 결과값만 산출하겠다는 의미를 명확히 구분하기 위해서
        };
    }

}
