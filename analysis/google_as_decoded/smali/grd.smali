.class final Lgrd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Landroid/service/textclassifier/TextClassifierService$Callback;


# instance fields
.field final synthetic a:Landroid/view/textclassifier/TextSelection$Request;

.field final synthetic b:Landroid/service/textclassifier/TextClassifierService$Callback;

.field final synthetic c:Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;


# direct methods
.method public constructor <init>(Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;Landroid/view/textclassifier/TextSelection$Request;Landroid/service/textclassifier/TextClassifierService$Callback;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lgrd;->a:Landroid/view/textclassifier/TextSelection$Request;

    .line 2
    .line 3
    iput-object p3, p0, Lgrd;->b:Landroid/service/textclassifier/TextClassifierService$Callback;

    .line 4
    .line 5
    iput-object p1, p0, Lgrd;->c:Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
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
.method public final onFailure(Ljava/lang/CharSequence;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lgrd;->b:Landroid/service/textclassifier/TextClassifierService$Callback;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Landroid/service/textclassifier/TextClassifierService$Callback;->onFailure(Ljava/lang/CharSequence;)V

    .line 4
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

.method public final synthetic onSuccess(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Lbqc;

    .line 2
    .line 3
    iget v0, p1, Lbqc;->a:I

    .line 4
    .line 5
    iget v1, p1, Lbqc;->b:I

    .line 6
    .line 7
    new-instance v2, Landroid/view/textclassifier/TextSelection$Builder;

    .line 8
    .line 9
    invoke-direct {v2, v0, v1}, Landroid/view/textclassifier/TextSelection$Builder;-><init>(II)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p1, Lbqc;->d:Llgq;

    .line 13
    .line 14
    move-object v1, v0

    .line 15
    check-cast v1, Llmc;

    .line 16
    .line 17
    iget v1, v1, Llmc;->c:I

    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    :goto_0
    if-ge v3, v1, :cond_1

    .line 21
    .line 22
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Lbpg;

    .line 27
    .line 28
    iget-object v5, v4, Lbpg;->a:Ljava/lang/String;

    .line 29
    .line 30
    const-string v6, "entity"

    .line 31
    .line 32
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v5

    .line 36
    if-eqz v5, :cond_0

    .line 37
    .line 38
    invoke-static {v4}, Lgkb;->h(Lbpg;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v5

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    iget-object v5, v4, Lbpg;->a:Ljava/lang/String;

    .line 44
    .line 45
    :goto_1
    iget v4, v4, Lbpg;->b:F

    .line 46
    .line 47
    invoke-virtual {v2, v5, v4}, Landroid/view/textclassifier/TextSelection$Builder;->setEntityType(Ljava/lang/String;F)Landroid/view/textclassifier/TextSelection$Builder;

    .line 48
    .line 49
    .line 50
    add-int/lit8 v3, v3, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    iget-object p1, p1, Lbqc;->c:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v2, p1}, Landroid/view/textclassifier/TextSelection$Builder;->setId(Ljava/lang/String;)Landroid/view/textclassifier/TextSelection$Builder;

    .line 56
    .line 57
    .line 58
    sget p1, Lus;->a:I

    .line 59
    .line 60
    invoke-virtual {v2}, Landroid/view/textclassifier/TextSelection$Builder;->build()Landroid/view/textclassifier/TextSelection;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iget-object v0, p0, Lgrd;->c:Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;

    .line 65
    .line 66
    iget-object v1, p0, Lgrd;->a:Landroid/view/textclassifier/TextSelection$Request;

    .line 67
    .line 68
    invoke-virtual {v1}, Landroid/view/textclassifier/TextSelection$Request;->getText()Ljava/lang/CharSequence;

    .line 69
    .line 70
    .line 71
    iget-object v0, v0, Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;->c:Lj$/util/Optional;

    .line 72
    .line 73
    invoke-virtual {v0}, Lj$/util/Optional;->isPresent()Z

    .line 74
    .line 75
    .line 76
    iget-object p0, p0, Lgrd;->b:Landroid/service/textclassifier/TextClassifierService$Callback;

    .line 77
    .line 78
    invoke-interface {p0, p1}, Landroid/service/textclassifier/TextClassifierService$Callback;->onSuccess(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    return-void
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
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
