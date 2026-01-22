.class final Lhs;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lhs;->b:I

    .line 2
    .line 3
    iput-object p1, p0, Lhs;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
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
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 2

    .line 1
    iget v0, p0, Lhs;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lhs;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lhy;

    .line 8
    .line 9
    iget-object v0, v0, Lhy;->b:Lhx;

    .line 10
    .line 11
    invoke-interface {v0}, Lhx;->u()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lhs;->a:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lhy;

    .line 20
    .line 21
    invoke-virtual {v0}, Lhy;->b()V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object v0, p0, Lhs;->a:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v0, Lhy;

    .line 27
    .line 28
    invoke-virtual {v0}, Lhy;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void

    .line 38
    :cond_2
    iget-object v0, p0, Lhs;->a:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Lhu;

    .line 41
    .line 42
    iget-object v0, v0, Lhu;->d:Lhy;

    .line 43
    .line 44
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 45
    .line 46
    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_3

    .line 49
    .line 50
    iget-object v1, p0, Lhs;->a:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, Lhu;

    .line 53
    .line 54
    iget-object v1, v1, Lhu;->c:Landroid/graphics/Rect;

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_3

    .line 61
    .line 62
    iget-object v0, p0, Lhs;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v0, Lhu;

    .line 65
    .line 66
    invoke-virtual {v0}, Lhu;->n()V

    .line 67
    .line 68
    .line 69
    iget-object p0, p0, Lhs;->a:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p0, Lhu;

    .line 72
    .line 73
    invoke-static {p0}, Lhu;->m(Lhu;)V

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_3
    iget-object p0, p0, Lhs;->a:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p0, Lke;

    .line 80
    .line 81
    invoke-virtual {p0}, Lke;->k()V

    .line 82
    .line 83
    .line 84
    return-void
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
.end method
