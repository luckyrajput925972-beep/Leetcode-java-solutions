/**
 * @param {number} num
 * @return {number}
 */
var addDigits = function(num) {
    if(num==0)return 0;
    
   while(num>9){
    let n=num%10;

   let m=Math.floor(num/10);
    num=m+n;

   }
   return num;
};