.class public final synthetic Lfbl;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field private final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lfbk;Lewl;I)V
    .locals 0

    .line 1
    iput p3, p0, Lfbl;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lfbl;->b:Ljava/lang/Object;

    iput-object p2, p0, Lfbl;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lfbm;Lgaa;I)V
    .locals 0

    .line 2
    iput p3, p0, Lfbl;->c:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lfbl;->a:Ljava/lang/Object;

    iput-object p2, p0, Lfbl;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget v0, p0, Lfbl;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lfbl;->a:Ljava/lang/Object;

    .line 6
    .line 7
    iget-object p0, p0, Lfbl;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Lewq;

    .line 10
    .line 11
    check-cast p0, Lfbk;

    .line 12
    .line 13
    iget-object p0, p0, Lfbk;->a:Lfbo;

    .line 14
    .line 15
    iget-object p0, p0, Lfbo;->c:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {p0, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    iget-object v0, p0, Lfbl;->b:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lgaa;

    .line 24
    .line 25
    iget-boolean v0, v0, Lgaa;->b:Z

    .line 26
    .line 27
    iget-object p0, p0, Lfbl;->a:Ljava/lang/Object;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    check-cast p0, Lfbm;

    .line 32
    .line 33
    iget-object v0, p0, Lfbm;->a:Lfbo;

    .line 34
    .line 35
    iget-object v1, v0, Lfbo;->a:Leyu;

    .line 36
    .line 37
    sget-object v2, Lews;->f:Lews;

    .line 38
    .line 39
    iget-object v0, v0, Lfbo;->d:Leyt;

    .line 40
    .line 41
    invoke-interface {v1, v2, v0}, Leyu;->f(Lews;Leyt;)V

    .line 42
    .line 43
    .line 44
    iget-object p0, p0, Lfbm;->a:Lfbo;

    .line 45
    .line 46
    invoke-virtual {p0}, Lfbo;->i()V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :cond_1
    check-cast p0, Lfbm;

    .line 51
    .line 52
    iget-object v0, p0, Lfbm;->a:Lfbo;

    .line 53
    .line 54
    iget-object v1, v0, Lfbo;->a:Leyu;

    .line 55
    .line 56
    sget-object v2, Lews;->f:Lews;

    .line 57
    .line 58
    iget-object v0, v0, Lfbo;->d:Leyt;

    .line 59
    .line 60
    invoke-interface {v1, v2, v0}, Leyu;->j(Lews;Leyt;)V

    .line 61
    .line 62
    .line 63
    iget-object p0, p0, Lfbm;->a:Lfbo;

    .line 64
    .line 65
    iget-object p0, p0, Lfbo;->c:Ljava/util/List;

    .line 66
    .line 67
    invoke-interface {p0}, Ljava/util/List;->clear()V

    .line 68
    .line 69
    .line 70
    return-void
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
