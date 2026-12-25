package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] coeffs;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		// TODO (Question 1): implement
		this.coeffs = new double[1];
	}
	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// TODO (Question 1): implement
		double[] coefCopy = Arrays.copyOf(coefficients, coefficients.length);
		this.coeffs = coefCopy; 
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// TODO (Question 1): implement
		// first non-zero index from the back 
		for (int i = this.coeffs.length - 1; i >= 0; i--) {
			if (this.coeffs[i]!= 0.0){return i;} // returns degree at the index 
		}
		return 0; 
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		// TODO (Question 1): implement
		double[] coefCopy = Arrays.copyOf(this.coeffs, this.coeffs.length);
		if(n >= this.coeffs.length){return 0.0;} // avoids error 
		else{return coefCopy[n]; }
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		// TODO (Question 2): implement
		// copy, increase the length as needed 
		double[] setCopy = Arrays.copyOf(this.coeffs, Math.max(this.coeffs.length,n+1));
		setCopy[n] = c; // assigns the new coefficient 
		this.coeffs = setCopy;
		// no return needed 
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		// TODO (Question 3): implement
		double[] newCopy = Arrays.copyOf(this.coeffs, Math.max(this.coeffs.length, polynomial.coeffs.length));
		for (int i = 0; i < newCopy.length; i++) {
			if (i< polynomial.coeffs.length){
				newCopy[i] = newCopy[i]+ polynomial.coeffs[i];
			}
		}
		return new Polynomial(newCopy);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] newCopy = Arrays.copyOf(this.coeffs,this.coeffs.length);
		for (int i = 0; i < newCopy.length; i++) {
			newCopy[i] = a*newCopy[i];
		}
		return new Polynomial(newCopy);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double[] coeffs = this.coeffs;
		double res = 0.0;
		for (int i = 0; i < coeffs.length; i++) {
			double xpow = Math.pow(x,i); //power by index 
			res += (coeffs[i]*xpow);
		}
		// TODO (Question 4): implement
		return res;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// TODO (Question 5): implement
		if (this.getDegree() == 0){ return new Polynomial();}
		else {
			double [] poltagCoeffs = new double[this.coeffs.length - 1];
			for (int i = 1; i < this.coeffs.length; i++) {
				poltagCoeffs[i-1] = i*this.coeffs[i];
				}
			return new Polynomial(poltagCoeffs);
			}
			

	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		// TODO (Question 6): implement
		Polynomial firstdev = this.getFirstDerivation();
		Polynomial seconddev = firstdev.getFirstDerivation();

		double firstvalue = firstdev.computePolynomial(x);
		return (firstvalue == 0.0 && seconddev.computePolynomial(x) != 0.0);
	}
}
