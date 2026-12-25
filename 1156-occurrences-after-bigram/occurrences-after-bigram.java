class Solution {
    public String[] findOcurrences(String text, String first, String second) {
        String[] arr = text.split(" ");
        List<String> lst = new ArrayList<>();
        for(int i = 0;i+2<arr.length;i++){
            if(arr[i].equals(first)&&arr[i+1].equals(second)) lst.add(arr[i+2]);
        }
        return lst.toArray(new String[0]);
    }
}