package com.tcs.CakeBaker;

import com.tcs.Interfaces.Frosting;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("chocolatefrosting")
public class ChocolateFrosting implements Frosting {

    @Override
    public String getFrostingType() {
        return "Frosting for chocolate";
    }
}
