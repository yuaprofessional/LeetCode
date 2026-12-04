class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) 
    {
        Arrays.sort(boxTypes, (a,b) -> Integer.compare(b[1],a[1]));

        int cap = truckSize;
        int units = 0;
        int i = 0;
        while(cap > 0 && i < boxTypes.length)
        {
            if(cap >= boxTypes[i][0])
            {
                cap = cap - boxTypes[i][0];
                units += boxTypes[i][0] * boxTypes[i][1];
                i++;
            }
            else
            {
                units += cap * boxTypes[i][1];
                cap = 0;
            }
        }

        return units;

    }
}