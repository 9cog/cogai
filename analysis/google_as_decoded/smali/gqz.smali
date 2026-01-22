.class public final synthetic Lgqz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;I)V
    .locals 0

    .line 1
    iput p2, p0, Lgqz;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lgqz;->a:Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;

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
.method public final run()V
    .locals 2

    .line 1
    iget v0, p0, Lgqz;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    new-instance v0, Lgqz;

    .line 9
    .line 10
    iget-object p0, p0, Lgqz;->a:Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;

    .line 11
    .line 12
    invoke-direct {v0, p0, v1}, Lgqz;-><init>(Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;I)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0}, Ldwy;->h(Ljava/lang/Runnable;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;->d:Ledc;

    .line 19
    .line 20
    new-instance v0, Lgqy;

    .line 21
    .line 22
    invoke-direct {v0}, Lgqy;-><init>()V

    .line 23
    .line 24
    .line 25
    invoke-interface {p0, v0}, Ledc;->c(Ledb;)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :cond_0
    iget-object p0, p0, Lgqz;->a:Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;

    .line 30
    .line 31
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;->b:Lnco;

    .line 32
    .line 33
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Lgnv;

    .line 38
    .line 39
    invoke-interface {p0}, Lgnv;->j()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :cond_1
    iget-object p0, p0, Lgqz;->a:Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;

    .line 44
    .line 45
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/textclassifier/service/QAiaiTextClassifierService;->b:Lnco;

    .line 46
    .line 47
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    check-cast p0, Lgnv;

    .line 52
    .line 53
    invoke-interface {p0}, Lgnv;->k()V

    .line 54
    .line 55
    .line 56
    return-void
    .line 57
    .line 58
    .line 59
.end method
