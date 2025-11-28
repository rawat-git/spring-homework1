package com.tcs.CakeBaker;

import com.tcs.Interfaces.Frosting;
import com.tcs.Interfaces.Syrup;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class CakeBaker {

   private final Frosting frosting;

   private final Syrup syrup;

    public CakeBaker(@Qualifier("strawberrysyrup")Syrup syrup, @Qualifier("chocolatefrosting") Frosting frosting){
        this.frosting = frosting;
        this.syrup = syrup;
    }

    public void bakeCake(){
        System.out.println("Cake baked using " + this.frosting.getFrostingType() + " and " + this.syrup.getSyrupType());
    }
}
