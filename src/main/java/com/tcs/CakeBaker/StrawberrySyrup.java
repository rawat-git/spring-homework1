package com.tcs.CakeBaker;

import com.tcs.Interfaces.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Qualifier("strawberrysyrup")
public class StrawberrySyrup implements Syrup {

    @Override
    public String getSyrupType() {
        return "Syrup for Strawberry";
    }
}
