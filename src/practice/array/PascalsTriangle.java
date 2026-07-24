package practice.array;

import java.util.ArrayList;
import java.util.List;

public class PascalsTriangle {
    class Solution {
        public List<List<Integer>> generate(int numRows) {
            List<List<Integer>> result = new ArrayList<>();
            if(numRows >= 1 ){
                result.add(List.of(1));
            }
            if(numRows >= 2){
                result.add(List.of(1, 1));
            }
            for (int i = 3; i<= numRows; i++){
                List<Integer> newRow = new ArrayList<>();
                List<Integer> preRow = result.get(i - 2);
                newRow.add(1);
                for(int j = 1; j < i -1; j++){
                    newRow.add(preRow.get(j-1) + preRow.get(j));

                }
                newRow.add(1);
                result.add(newRow);
            }

            return result;
        }
    }
}
