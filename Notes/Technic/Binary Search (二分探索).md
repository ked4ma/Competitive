# 平均値を求めるような問題との相性は意外といいという話
- https://atcoder.jp/contests/abc488/tasks/abc488_e
区間 $[l,r)$ 平均値がX未満になるものの数 を求めたいような場合を考える
まずは 「$a, b, c$ の平均がX未満」という条件を考えると
$$
\begin{align}
\frac{a + b + c}{1 + 1 + 1} < X
\end{align}
$$
これを移項したりすると、以下のように変換できる
$$
\begin{align}
\frac{a + b + c}{1 + 1 + 1} <& X \\
a + b + c <& X (1 + 1 + 1) \\
(a - X) + (b - X) + (c - X) <& 0
\end{align}
$$
このようにすると、分母やXのために扱いづらかったものが、それぞれで考えれば良くなるようにすることができる。
これをもとにある数列 $A$ で考えてみると、$A$ の累積和を $S$ としたとき
$$
\begin{align}
区間[l,r)の和 = \frac{S_r - S_l}{r - l}
\end{align}
$$
とできる。これが $X$ 未満なものを探したいので先程のように式変形すると
$$
\begin{align}
\frac{S_r - S_l}{r - l} <& X \\
S_r - S_l <& X(r - l) \\
S_r - rX <& S_l - lX
\end{align}
$$
これにより、ある $r$ から見たとき条件を満たす $l$ の数を数え上げることができる (fenwick-tree)
これができればあとはbinary searchが可能