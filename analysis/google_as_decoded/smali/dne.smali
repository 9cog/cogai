.class public final synthetic Ldne;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Ldnn;

.field public final synthetic b:Ldnl;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Ldnn;Ldnl;I)V
    .locals 0

    .line 1
    iput p3, p0, Ldne;->c:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ldne;->a:Ldnn;

    .line 7
    .line 8
    iput-object p2, p0, Ldne;->b:Ldnl;

    .line 9
    .line 10
    return-void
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
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 5

    .line 1
    iget v0, p0, Ldne;->c:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_4

    .line 5
    .line 6
    if-eq v0, v1, :cond_2

    .line 7
    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_0

    .line 10
    .line 11
    check-cast p1, Lj$/util/Optional;

    .line 12
    .line 13
    iget-object v0, p0, Ldne;->b:Ldnl;

    .line 14
    .line 15
    new-instance v2, Ldmy;

    .line 16
    .line 17
    iget-object p0, p0, Ldne;->a:Ldnn;

    .line 18
    .line 19
    invoke-direct {v2, p0, p1, v0, v1}, Ldmy;-><init>(Ldnn;Ljava/lang/Object;Ldnl;I)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2}, Ldor;->a(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    check-cast p1, Ldor;

    .line 27
    .line 28
    iget-object p1, p0, Ldne;->b:Ldnl;

    .line 29
    .line 30
    iget-object p1, p1, Ldnl;->a:Landroid/view/ViewGroup;

    .line 31
    .line 32
    invoke-static {p1}, Ldor;->d(Landroid/view/ViewGroup;)Landroid/widget/ImageView;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    if-eqz p1, :cond_1

    .line 37
    .line 38
    iget-object p0, p0, Ldne;->a:Ldnn;

    .line 39
    .line 40
    invoke-virtual {p1}, Landroid/widget/ImageView;->isSelected()Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    xor-int/2addr v0, v1

    .line 45
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setSelected(Z)V

    .line 46
    .line 47
    .line 48
    iget-object p0, p0, Ldnn;->c:Lcpc;

    .line 49
    .line 50
    invoke-interface {p0, v0}, Lcpc;->u(Z)V

    .line 51
    .line 52
    .line 53
    :cond_1
    return-void

    .line 54
    :cond_2
    check-cast p1, Ldor;

    .line 55
    .line 56
    iget-object p1, p0, Ldne;->b:Ldnl;

    .line 57
    .line 58
    iget-object p1, p1, Ldnl;->a:Landroid/view/ViewGroup;

    .line 59
    .line 60
    invoke-static {p1}, Ldor;->d(Landroid/view/ViewGroup;)Landroid/widget/ImageView;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    iget-object p0, p0, Ldne;->a:Ldnn;

    .line 67
    .line 68
    iget-object p0, p0, Ldnn;->c:Lcpc;

    .line 69
    .line 70
    invoke-interface {p0}, Lcpc;->H()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    invoke-virtual {p1, p0}, Landroid/widget/ImageView;->setSelected(Z)V

    .line 75
    .line 76
    .line 77
    :cond_3
    return-void

    .line 78
    :cond_4
    check-cast p1, Ldor;

    .line 79
    .line 80
    iget-object p1, p0, Ldne;->b:Ldnl;

    .line 81
    .line 82
    iget-boolean v0, p1, Ldnl;->f:Z

    .line 83
    .line 84
    if-eqz v0, :cond_5

    .line 85
    .line 86
    goto :goto_2

    .line 87
    :cond_5
    iget-object p0, p0, Ldne;->a:Ldnn;

    .line 88
    .line 89
    invoke-virtual {p0}, Ldnn;->Z()Z

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    const/4 v2, 0x0

    .line 94
    if-eqz v0, :cond_6

    .line 95
    .line 96
    iget-object v0, p1, Ldnl;->e:Ljava/util/Locale;

    .line 97
    .line 98
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 99
    .line 100
    invoke-static {v0, v3}, Lj$/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    iget-object v0, p0, Ldnn;->m:Lj$/util/Optional;

    .line 107
    .line 108
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    if-eqz v0, :cond_6

    .line 113
    .line 114
    iget-object p0, p0, Ldnn;->m:Lj$/util/Optional;

    .line 115
    .line 116
    invoke-virtual {p0}, Lj$/util/Optional;->get()Ljava/lang/Object;

    .line 117
    .line 118
    .line 119
    move-result-object p0

    .line 120
    check-cast p0, Ljava/lang/Boolean;

    .line 121
    .line 122
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 123
    .line 124
    .line 125
    move-result p0

    .line 126
    if-eqz p0, :cond_6

    .line 127
    .line 128
    move p0, v1

    .line 129
    goto :goto_0

    .line 130
    :cond_6
    move p0, v2

    .line 131
    :goto_0
    iget-object v0, p1, Ldnl;->a:Landroid/view/ViewGroup;

    .line 132
    .line 133
    invoke-static {v0}, Ldor;->d(Landroid/view/ViewGroup;)Landroid/widget/ImageView;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    const/16 v3, 0x8

    .line 138
    .line 139
    if-eqz v0, :cond_8

    .line 140
    .line 141
    if-eq v1, p0, :cond_7

    .line 142
    .line 143
    move v4, v3

    .line 144
    goto :goto_1

    .line 145
    :cond_7
    move v4, v2

    .line 146
    :goto_1
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 147
    .line 148
    .line 149
    :cond_8
    iget-object p1, p1, Ldnl;->a:Landroid/view/ViewGroup;

    .line 150
    .line 151
    const v0, 0x7f0a012e

    .line 152
    .line 153
    .line 154
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->findViewById(I)Landroid/view/View;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    if-eqz p1, :cond_a

    .line 159
    .line 160
    if-eq v1, p0, :cond_9

    .line 161
    .line 162
    move v2, v3

    .line 163
    :cond_9
    invoke-virtual {p1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 164
    .line 165
    .line 166
    :cond_a
    :goto_2
    return-void
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final synthetic andThen(Ljava/util/function/Consumer;)Ljava/util/function/Consumer;
    .locals 2

    .line 1
    iget v0, p0, Ldne;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 7
    .line 8
    const/4 v1, 0x2

    .line 9
    if-eq v0, v1, :cond_0

    .line 10
    .line 11
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :cond_2
    invoke-static {p0, p1}, Lj$/util/function/Consumer$-CC;->$default$andThen(Ljava/util/function/Consumer;Ljava/util/function/Consumer;)Ljava/util/function/Consumer;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
