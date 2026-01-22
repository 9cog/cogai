.class public final Lcom/google/android/gms/internal/play_billing/h6;
.super Lcom/google/android/gms/internal/play_billing/c2;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/n3;


# direct methods
.method private constructor <init>()V
    .locals 1

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/i6;->B()Lcom/google/android/gms/internal/play_billing/i6;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/play_billing/c2;-><init>(Lcom/google/android/gms/internal/play_billing/g2;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/android/gms/internal/play_billing/g6;)V
    .locals 0

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/i6;->B()Lcom/google/android/gms/internal/play_billing/i6;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/play_billing/c2;-><init>(Lcom/google/android/gms/internal/play_billing/g2;)V

    return-void
.end method


# virtual methods
.method public final n(Z)Lcom/google/android/gms/internal/play_billing/h6;
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/c2;->k()V

    iget-object p1, p0, Lcom/google/android/gms/internal/play_billing/c2;->f:Lcom/google/android/gms/internal/play_billing/g2;

    check-cast p1, Lcom/google/android/gms/internal/play_billing/i6;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lcom/google/android/gms/internal/play_billing/i6;->C(Lcom/google/android/gms/internal/play_billing/i6;Z)V

    return-object p0
.end method
