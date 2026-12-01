class Solution {
    public void rotate(int[][] a) {
        for(int r=0;r<a.length;r++) {
			for(int c=r+1;c<a[r].length;c++) {
				int t=a[r][c];
				a[r][c]=a[c][r];
				a[c][r]=t;
            }
        }
        for(int i=0;i<a.length;i++) {
			int left=0,right=a[i].length-1;
			while(left<right) {
				int t=a[i][left];
				a[i][left]=a[i][right];
				a[i][right]=t;
				left++;right--;
			}
		}
    }
}