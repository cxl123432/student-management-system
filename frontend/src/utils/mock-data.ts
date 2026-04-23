import type { Student, Clazz, Score, StatsData } from '@/types'

export const mockStudents: Student[] = [
  { id: 1, sno: '2024001001', name: '张三', gender: '男', age: 18, phone: '13800138001', clazzName: '计算机1班' },
  { id: 2, sno: '2024001002', name: '李四', gender: '女', age: 17, phone: '13800138002', clazzName: '计算机1班' },
  { id: 3, sno: '2024001003', name: '王五', gender: '男', age: 18, phone: '13800138003', clazzName: '计算机1班' },
  { id: 4, sno: '2024001004', name: '赵六', gender: '女', age: 19, phone: '13800138004', clazzName: '计算机2班' },
  { id: 5, sno: '2024001005', name: '孙七', gender: '男', age: 18, phone: '13800138005', clazzName: '计算机2班' },
  { id: 6, sno: '2024001006', name: '周八', gender: '女', age: 17, phone: '13800138006', clazzName: '软件1班' },
  { id: 7, sno: '2024001007', name: '吴九', gender: '男', age: 18, phone: '13800138007', clazzName: '软件1班' },
  { id: 8, sno: '2024001008', name: '郑十', gender: '女', age: 19, phone: '13800138008', clazzName: '网络1班' },
]

export const mockClazzs: Clazz[] = [
  { id: 1, name: '计算机1班', grade: '2024级', major: '计算机应用技术', teacher: '张老师', studentCount: 35 },
  { id: 2, name: '计算机2班', grade: '2024级', major: '计算机应用技术', teacher: '李老师', studentCount: 32 },
  { id: 3, name: '软件1班', grade: '2024级', major: '软件工程', teacher: '王老师', studentCount: 30 },
  { id: 4, name: '网络1班', grade: '2023级', major: '计算机网络技术', teacher: '赵老师', studentCount: 28 },
  { id: 5, name: '大数据1班', grade: '2023级', major: '大数据技术', teacher: '刘老师', studentCount: 25 },
]

export const mockScores: Score[] = [
  { id: 1, studentId: 1, studentName: '张三', courseId: 1, courseName: 'Java程序设计', score: 85.5 },
  { id: 2, studentId: 1, studentName: '张三', courseId: 2, courseName: 'Python基础', score: 92.0 },
  { id: 3, studentId: 2, studentName: '李四', courseId: 1, courseName: 'Java程序设计', score: 95.0 },
  { id: 4, studentId: 2, studentName: '李四', courseId: 2, courseName: 'Python基础', score: 88.5 },
  { id: 5, studentId: 3, studentName: '王五', courseId: 1, courseName: 'Java程序设计', score: 72.5 },
  { id: 6, studentId: 3, studentName: '王五', courseId: 2, courseName: 'Python基础', score: 80.0 },
  { id: 7, studentId: 4, studentName: '赵六', courseId: 1, courseName: 'Java程序设计', score: 88.0 },
  { id: 8, studentId: 4, studentName: '赵六', courseId: 2, courseName: 'Python基础', score: 91.5 },
]

export const mockStats: StatsData = {
  studentCount: 150,
  clazzCount: 5
}
