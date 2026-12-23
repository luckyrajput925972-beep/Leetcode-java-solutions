/**
 * @param {number} x
 * @return {boolean}
 */
var isPalindrome = function(x) {
    let n=x;
    if(x<0)return false;
    
    if(x==10)return false;
    let rev=0;
    while(n>0){
        let temp=n%10;
         rev=temp+rev*10;
        n=Math.floor(n/10);
    }
 

    return rev===x;
};