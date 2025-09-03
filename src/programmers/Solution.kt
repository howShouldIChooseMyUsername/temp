package programmers

class Solution {
    fun solution(n: Int, w: Int, num: Int): MutableList<MutableList<Int?>?> {// Int {
        val ROW = n / w
        val ROWPLUSALPHA = n % w
        var boxesList = mutableListOf<MutableList<Int?>?>(null) // 디폴트 메서드

        var head = 1
        var tail = head + (w - 1)
        superForMethod@ for (nowRow in 1..ROW + 1) {

            if (nowRow == ROW + 1) {
                if (ROWPLUSALPHA == 0) {
                    break@superForMethod
                }
                // todo: 찌끄레기 남았을때 구현
                if (nowRow % 2 == 0) {
                    var tempBoxes = mutableListOf<Int?>(null)
                    for (boxes in w * ROW + ROWPLUSALPHA  downTo head) {
                        tempBoxes.add(boxes) // 6,5,4,3,2,1 같이 들어갈것으로 예상
                    }
                    tempBoxes.remove(null)
                    boxesList.add(tempBoxes)

                    break@superForMethod
                } else {
                    var tempBoxes = mutableListOf<Int?>(null)
                    for ( boxes in head .. tail) {
                        tempBoxes.add(boxes)
                    }
                    tempBoxes.remove(null)
                    boxesList.add(tempBoxes)

                    break@superForMethod
                }
            }

            if (nowRow % 2 == 0 ){
                var tempBoxes = mutableListOf<Int?>(null)
                for (boxes in tail downTo head) {
                    // 역순일때 구현해야함
                    tempBoxes.add(boxes) // 6,5,4,3,2,1 같이 들어갈것으로 예상
                }
                tempBoxes.remove(null)
                boxesList.add(tempBoxes)

                head += w
                tail = head + w - 1
                break
            } else {
                var tempBoxes = mutableListOf<Int?>(null)
                for(boxes in head .. tail ) { // ROW는 1줄부터 시작, 테스트 케이스 1번 기준 3까지
                    tempBoxes.add(boxes) // 1,2,3,4,5,6부터 들어감
                }
                tempBoxes.remove(null)
                boxesList.add(tempBoxes)

                head += w
                tail = head + w - 1
                break
            }
        }
//        var answer: Int = 0
        boxesList.remove(null)
        return boxesList
    }
}