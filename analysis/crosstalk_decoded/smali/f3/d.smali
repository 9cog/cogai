.class final Lf3/d;
.super Lf3/j;
.source "SourceFile"


# instance fields
.field private final f:Lcom/google/android/gms/common/api/internal/c;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/common/api/internal/c;)V
    .locals 0

    invoke-direct {p0}, Lf3/j;-><init>()V

    iput-object p1, p0, Lf3/d;->f:Lcom/google/android/gms/common/api/internal/c;

    return-void
.end method


# virtual methods
.method public final U(Le3/h;)V
    .locals 1

    new-instance v0, Lf3/c;

    invoke-direct {v0, p0, p1}, Lf3/c;-><init>(Lf3/d;Le3/h;)V

    iget-object p1, p0, Lf3/d;->f:Lcom/google/android/gms/common/api/internal/c;

    invoke-virtual {p1, v0}, Lcom/google/android/gms/common/api/internal/c;->c(Lcom/google/android/gms/common/api/internal/c$b;)V

    return-void
.end method
