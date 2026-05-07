package hw.ch12;

// 수정된(추가된) 부분 1: Border를 상속받아 행 번호를 붙여주는 구체적인 데코레이터 클래스 구현
public class NumberedBorder extends Border {
    public NumberedBorder(Display display) {
        super(display);
    }

    @Override
    public int getColumns() {
        // 수정된(추가된) 부분 2: 행 번호 영역("%2d |")이 4글자이므로 내용물 폭에 4를 더함
        return display.getColumns() + 4;
    }

    @Override
    public int getRows() {
        // 수정된(추가된) 부분 3: 행 수는 내용물과 동일함
        return display.getRows();
    }

    @Override
    public String getRowText(int row) {
        // 수정된(추가된) 부분 4: 행 번호를 1부터 시작하여 "%2d |" 형식으로 붙여서 반환
        return String.format("%2d |", row + 1) + display.getRowText(row);
    }
}