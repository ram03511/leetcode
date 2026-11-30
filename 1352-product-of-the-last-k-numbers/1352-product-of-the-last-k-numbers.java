class ProductOfNumbers {
    List<Integer> ans = new ArrayList<>();

    public ProductOfNumbers() {
        ans.add(1);
    }

    public void add(int num) {
        if (num == 0) {
            ans.clear();
            ans.add(1);
        } else {
            ans.add(ans.get(ans.size() - 1) * num);
        }
    }

    public int getProduct(int k) {
        if (k >= ans.size()) {
            return 0;
        }
        return ans.get(ans.size() - 1) / ans.get(ans.size() - 1 - k);
    }
}