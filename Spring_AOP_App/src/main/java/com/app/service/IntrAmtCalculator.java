package com.app.service;

public class IntrAmtCalculator {
public float calcIntrAmt(float pamt,float rate,float time) {
	return (pamt*rate*time)/100.0f;
}
}
