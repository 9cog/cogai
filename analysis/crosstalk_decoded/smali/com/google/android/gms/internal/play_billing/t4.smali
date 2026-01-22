.class public final Lcom/google/android/gms/internal/play_billing/t4;
.super Ljava/util/AbstractList;
.source "SourceFile"

# interfaces
.implements Ljava/util/RandomAccess;
.implements Lcom/google/android/gms/internal/play_billing/u2;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private final e:Lcom/google/android/gms/internal/play_billing/u2;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/internal/play_billing/u2;)V
    .locals 0

    invoke-direct {p0}, Ljava/util/AbstractList;-><init>()V

    iput-object p1, p0, Lcom/google/android/gms/internal/play_billing/t4;->e:Lcom/google/android/gms/internal/play_billing/u2;

    return-void
.end method

.method static bridge synthetic g(Lcom/google/android/gms/internal/play_billing/t4;)Lcom/google/android/gms/internal/play_billing/u2;
    .locals 0

    iget-object p0, p0, Lcom/google/android/gms/internal/play_billing/t4;->e:Lcom/google/android/gms/internal/play_billing/u2;

    return-object p0
.end method


# virtual methods
.method public final b()Lcom/google/android/gms/internal/play_billing/u2;
    .locals 0

    return-object p0
.end method

.method public final c(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/t4;->e:Lcom/google/android/gms/internal/play_billing/u2;

    invoke-interface {v0, p1}, Lcom/google/android/gms/internal/play_billing/u2;->c(I)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final f()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/t4;->e:Lcom/google/android/gms/internal/play_billing/u2;

    invoke-interface {v0}, Lcom/google/android/gms/internal/play_billing/u2;->f()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic get(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/t4;->e:Lcom/google/android/gms/internal/play_billing/u2;

    check-cast v0, Lcom/google/android/gms/internal/play_billing/t2;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/play_billing/t2;->m(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    new-instance v0, Lcom/google/android/gms/internal/play_billing/s4;

    invoke-direct {v0, p0}, Lcom/google/android/gms/internal/play_billing/s4;-><init>(Lcom/google/android/gms/internal/play_billing/t4;)V

    return-object v0
.end method

.method public final l(Lcom/google/android/gms/internal/play_billing/f1;)V
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final listIterator(I)Ljava/util/ListIterator;
    .locals 1

    new-instance v0, Lcom/google/android/gms/internal/play_billing/r4;

    invoke-direct {v0, p0, p1}, Lcom/google/android/gms/internal/play_billing/r4;-><init>(Lcom/google/android/gms/internal/play_billing/t4;I)V

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget-object v0, p0, Lcom/google/android/gms/internal/play_billing/t4;->e:Lcom/google/android/gms/internal/play_billing/u2;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    return v0
.end method
