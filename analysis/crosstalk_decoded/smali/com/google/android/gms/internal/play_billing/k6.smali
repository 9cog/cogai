.class public final Lcom/google/android/gms/internal/play_billing/k6;
.super Lcom/google/android/gms/internal/play_billing/c2;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/play_billing/n3;


# direct methods
.method private constructor <init>()V
    .locals 1

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/m6;->B()Lcom/google/android/gms/internal/play_billing/m6;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/play_billing/c2;-><init>(Lcom/google/android/gms/internal/play_billing/g2;)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/android/gms/internal/play_billing/j6;)V
    .locals 0

    invoke-static {}, Lcom/google/android/gms/internal/play_billing/m6;->B()Lcom/google/android/gms/internal/play_billing/m6;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/play_billing/c2;-><init>(Lcom/google/android/gms/internal/play_billing/g2;)V

    return-void
.end method


# virtual methods
.method public final n(I)Lcom/google/android/gms/internal/play_billing/k6;
    .locals 1

    invoke-virtual {p0}, Lcom/google/android/gms/internal/play_billing/c2;->k()V

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/c2;->f:Lcom/google/android/gms/internal/play_billing/g2;

    check-cast v0, Lcom/google/android/gms/internal/play_billing/m6;

    invoke-static {v0, p1}, Lcom/google/android/gms/internal/play_billing/m6;->C(Lcom/google/android/gms/internal/play_billing/m6;I)V

    return-object p0
.end method
