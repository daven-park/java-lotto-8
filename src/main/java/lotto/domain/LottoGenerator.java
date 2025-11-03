package lotto.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;
import java.util.stream.Stream;

public class LottoGenerator {
    private final List<Lotto> lottoList;
    private List<Integer> winningNumbers;

    public LottoGenerator(int count){
        this.lottoList = Stream.generate(() ->
                        new Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6)
                                .stream().sorted().toList()))
                .limit(count)
                .toList();
    }

    public List<Lotto> getLottoList(){
        return lottoList;
    }
}
