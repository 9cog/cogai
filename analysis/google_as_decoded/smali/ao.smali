.class final Lao;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/LayoutInflater$Factory2;


# instance fields
.field final a:Lbd;


# direct methods
.method public constructor <init>(Lbd;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lao;->a:Lbd;

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 10

    .line 1
    const-class v0, Lak;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lao;->a:Lbd;

    new-instance p1, Lak;

    .line 2
    invoke-direct {p1, p3, p4, p0}, Lak;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;Lbd;)V

    return-object p1

    .line 3
    :cond_0
    const-string v0, "fragment"

    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    const/4 v1, 0x0

    if-nez p2, :cond_1

    goto/16 :goto_3

    :cond_1
    const-string p2, "class"

    .line 4
    invoke-interface {p4, v1, p2}, Landroid/util/AttributeSet;->getAttributeValue(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 5
    sget-object v2, Lb;->a:[I

    invoke-virtual {p3, p4, v2}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object v2

    const/4 v3, 0x0

    if-nez p2, :cond_2

    .line 6
    invoke-virtual {v2, v3}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object p2

    :cond_2
    const/4 v4, 0x1

    const/4 v5, -0x1

    .line 7
    invoke-virtual {v2, v4, v5}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result v6

    const/4 v7, 0x2

    .line 8
    invoke-virtual {v2, v7}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    move-result-object v8

    .line 9
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    if-eqz p2, :cond_12

    .line 10
    invoke-virtual {p3}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v2

    sget v9, Lal;->a:I

    .line 11
    :try_start_0
    invoke-static {v2, p2}, Lal;->a(Ljava/lang/ClassLoader;Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v2

    const-class v9, Lac;

    .line 12
    invoke-virtual {v9, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v2, :cond_12

    if-eqz p1, :cond_3

    .line 13
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v3

    :cond_3
    if-ne v3, v5, :cond_6

    if-ne v6, v5, :cond_5

    if-eqz v8, :cond_4

    move v3, v5

    move v6, v3

    goto :goto_0

    .line 14
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 15
    const-string p1, ": Must specify unique android:id, android:tag, or have a parent with an id for "

    invoke-static {p2, p4, p1}, La;->an(Ljava/lang/String;Landroid/util/AttributeSet;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    move v3, v5

    :cond_6
    :goto_0
    if-eq v6, v5, :cond_7

    .line 17
    iget-object v1, p0, Lao;->a:Lbd;

    .line 18
    invoke-virtual {v1, v6}, Lbd;->d(I)Lac;

    move-result-object v1

    :cond_7
    if-nez v1, :cond_8

    if-eqz v8, :cond_8

    iget-object v1, p0, Lao;->a:Lbd;

    .line 19
    invoke-virtual {v1, v8}, Lbd;->e(Ljava/lang/String;)Lac;

    move-result-object v1

    :cond_8
    if-nez v1, :cond_9

    if-eq v3, v5, :cond_9

    iget-object v1, p0, Lao;->a:Lbd;

    .line 20
    invoke-virtual {v1, v3}, Lbd;->d(I)Lac;

    move-result-object v1

    :cond_9
    if-nez v1, :cond_b

    iget-object p4, p0, Lao;->a:Lbd;

    .line 21
    invoke-virtual {p4}, Lbd;->g()Lal;

    move-result-object p4

    .line 22
    invoke-virtual {p3}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    .line 23
    invoke-virtual {p4, p2}, Lal;->b(Ljava/lang/String;)Lac;

    move-result-object v1

    .line 24
    iput-boolean v4, v1, Lac;->u:Z

    if-eqz v6, :cond_a

    move p3, v6

    goto :goto_1

    :cond_a
    move p3, v3

    .line 25
    :goto_1
    iput p3, v1, Lac;->E:I

    .line 26
    iput v3, v1, Lac;->F:I

    .line 27
    iput-object v8, v1, Lac;->G:Ljava/lang/String;

    .line 28
    iput-boolean v4, v1, Lac;->v:Z

    iget-object p3, p0, Lao;->a:Lbd;

    .line 29
    iput-object p3, v1, Lac;->A:Lbd;

    iget-object p3, p0, Lao;->a:Lbd;

    iget-object p4, p3, Lbd;->l:Lam;

    .line 30
    iput-object p4, v1, Lac;->B:Lam;

    iget-object p3, p3, Lbd;->l:Lam;

    iget-object p3, p3, Lam;->c:Landroid/content/Context;

    .line 31
    iget-object p3, v1, Lac;->g:Landroid/os/Bundle;

    invoke-virtual {v1}, Lac;->an()V

    iget-object p3, p0, Lao;->a:Lbd;

    .line 32
    invoke-virtual {p3, v1}, Lbd;->h(Lac;)Lbn;

    move-result-object p3

    .line 33
    invoke-static {v7}, Lbd;->V(I)Z

    move-result p4

    if-eqz p4, :cond_c

    .line 34
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    goto :goto_2

    .line 36
    :cond_b
    iget-boolean p3, v1, Lac;->v:Z

    if-nez p3, :cond_11

    .line 37
    iput-boolean v4, v1, Lac;->v:Z

    iget-object p3, p0, Lao;->a:Lbd;

    iput-object p3, v1, Lac;->A:Lbd;

    iget-object p3, p0, Lao;->a:Lbd;

    iget-object p4, p3, Lbd;->l:Lam;

    iput-object p4, v1, Lac;->B:Lam;

    iget-object p3, p3, Lbd;->l:Lam;

    iget-object p3, p3, Lam;->c:Landroid/content/Context;

    .line 38
    invoke-virtual {v1}, Lac;->an()V

    iget-object p3, p0, Lao;->a:Lbd;

    .line 39
    invoke-virtual {p3, v1}, Lbd;->i(Lac;)Lbn;

    move-result-object p3

    .line 40
    invoke-static {v7}, Lbd;->V(I)Z

    move-result p4

    if-eqz p4, :cond_c

    .line 41
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 42
    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 43
    :cond_c
    :goto_2
    check-cast p1, Landroid/view/ViewGroup;

    sget p4, Lzz;->a:I

    .line 44
    invoke-static {v1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p4, Laaa;

    .line 45
    invoke-direct {p4, v1, p1}, Laaa;-><init>(Lac;Landroid/view/ViewGroup;)V

    .line 46
    invoke-static {p4}, Lzz;->d(Laaf;)V

    .line 47
    invoke-static {v1}, Lzz;->b(Lac;)Lzy;

    move-result-object v0

    iget-object v2, v0, Lzy;->b:Ljava/util/Set;

    sget-object v3, Lzx;->d:Lzx;

    .line 48
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 49
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-static {v0, v2, v3}, Lzz;->e(Lzy;Ljava/lang/Class;Ljava/lang/Class;)Z

    move-result v2

    if-eqz v2, :cond_d

    .line 50
    invoke-static {v0, p4}, Lzz;->c(Lzy;Laaf;)V

    .line 51
    :cond_d
    iput-object p1, v1, Lac;->O:Landroid/view/ViewGroup;

    .line 52
    invoke-virtual {p3}, Lbn;->d()V

    .line 53
    invoke-virtual {p3}, Lbn;->c()V

    .line 54
    iget-object p1, v1, Lac;->P:Landroid/view/View;

    if-eqz p1, :cond_10

    if-eqz v6, :cond_e

    .line 55
    invoke-virtual {p1, v6}, Landroid/view/View;->setId(I)V

    .line 56
    :cond_e
    iget-object p1, v1, Lac;->P:Landroid/view/View;

    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_f

    .line 57
    iget-object p1, v1, Lac;->P:Landroid/view/View;

    invoke-virtual {p1, v8}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 58
    :cond_f
    iget-object p1, v1, Lac;->P:Landroid/view/View;

    new-instance p2, Lan;

    invoke-direct {p2, p0, p3}, Lan;-><init>(Lao;Lbn;)V

    invoke-virtual {p1, p2}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 59
    iget-object p0, v1, Lac;->P:Landroid/view/View;

    return-object p0

    .line 60
    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 61
    const-string p1, "Fragment "

    const-string p3, " did not create a view."

    invoke-static {p2, p1, p3}, La;->am(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 62
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 63
    :cond_11
    new-instance p0, Ljava/lang/IllegalArgumentException;

    new-instance p1, Ljava/lang/StringBuilder;

    .line 64
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {p4}, Landroid/util/AttributeSet;->getPositionDescription()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, ": Duplicate id 0x"

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    invoke-static {v6}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, ", tag "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, ", or parent id 0x"

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-static {v3}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, " with another fragment for "

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :catch_0
    :cond_12
    :goto_3
    return-object v1
.end method

.method public final onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    const/4 v0, 0x0

    .line 67
    invoke-virtual {p0, v0, p1, p2, p3}, Lao;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object p0

    return-object p0
.end method
